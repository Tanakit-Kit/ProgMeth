package gui;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;

import com.google.gson.Gson;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import logic.AnimatedObject;
import logic.DynamicObjectDetail;
import logic.GameManager;
import logic.MapData;
import logic.StaticObjectDetail;


public class GameScreen extends BaseSceneScreen{
	
	private final ArrayList<AnimatedObject> dynamicObject = new ArrayList<>();
	private ArrayList<ArrayList<String>> tiles ;
	private ArrayList<ArrayList<String>> objects ;
	private HashMap<String,StaticObjectDetail> staticObjectsDetail ; 
	private HashMap<String, DynamicObjectDetail> dynamicObjectsDetail ; 
	private HashMap<String, Image> staticImageCache = new HashMap<>();
	private HashMap<String, AnimatedObject> dynamicObjectCache = new HashMap<>();
	private MapData mapData;  




	Gson gson = new Gson(); // GSON object it will read json data and that data will store in ArrayList
	
	
	public static GameScreen instance;
	private GameScreen() {
		super();
	}
	public void addObject() {
		try (InputStream is = getClass().getClassLoader().getResourceAsStream("map/map1.json")) {
		    if (is == null) {
		        System.out.println("[ERROR] map1.json not found!");
		        return;
		    }
		    InputStreamReader reader = new InputStreamReader(is);
		    mapData = gson.fromJson(reader, MapData.class);
		    this.tiles = mapData.getTiles();
		    this.objects = mapData.getObjects();
		    this.staticObjectsDetail = mapData.getStaticObjectsDetail();
		    this.dynamicObjectsDetail = mapData.getDynamicObjectsDetail();

		    System.out.println("Tiles loaded? " + (tiles != null));
		    System.out.println("Objects loaded? " + (objects != null));
		    System.out.println("StaticObjectDetail loaded? " + (staticObjectsDetail != null));
		    
		} catch (IOException e) {
		    e.printStackTrace();
		}
		
	}
	public void preloadStaticImages() {
	    for (String tileName : staticObjectsDetail.keySet()) {
	        StaticObjectDetail detail = staticObjectsDetail.get(tileName);
	        if (detail != null) {
	            String url = detail.getStaticImageURL();
	            Image img = SceneManager.imageLoader(url);
	            staticImageCache.put(tileName, img);
	        }
	    }
	}
	
	public void preloadDynamicObjects() {
	    // สมมติ dynamicObjectsDetail ถูกโหลดแล้ว
		for (String objectName : dynamicObjectsDetail.keySet()) {
		    System.out.println("Loading dynamic object: " + objectName);
		    DynamicObjectDetail detail = dynamicObjectsDetail.get(objectName);
		    System.out.println("Frames for " + objectName + ": " + detail.getFrames());
		    if (detail.getFrames() == null) {
		        System.out.println("[ERROR] Frames is null for object: " + objectName);
		    }
		    AnimatedObject obj = new AnimatedObject(
		        objectName,
		        detail.getImageFrameURL(),  // array frame
		        detail.getX(),
		        detail.getY(),
		        detail.isInteractable(),
		        detail.isCollidable()
		    );
		    
		    dynamicObjectCache.put(objectName, obj);
		}

	}
	
	public void drawTiles(GraphicsContext gc) {
		if (tiles == null) {
	        System.out.println("[WARN] tiles is null → skipping drawTiles()");
	        return;
	    }
		for (int row = 0; row < tiles.size(); row++) {
	        for (int col = 0; col < tiles.get(row).size(); col++) {
	            String tileName = tiles.get(row).get(col);
	            if (tileName != null && !tileName.isEmpty()) {
	                Image image = staticImageCache.get(tileName);
	                if (image != null) {
	                	gc.drawImage(staticImageCache.get(tileName),GameManager.positionX(col), GameManager.positionY(row));
	                }
	                else {
	                    System.out.println("[WARN] Image not found in cache for tile: " + tileName);
	                }
	            }
	        }
	    }
	}

	
	public void drawObjects(GraphicsContext gc) {
	    for (int row = 0; row < objects.size(); row++) {
	        for (int col = 0; col < objects.get(row).size(); col++) {
	            String objectName = objects.get(row).get(col);
	            if (objectName != null && !objectName.isEmpty()) {
	            	if (dynamicObjectsDetail.containsKey(objectName)) {
	            	    continue;
	            	}
	            	Image image = staticImageCache.get(objectName);
	                if (image != null) {
	                	gc.drawImage(staticImageCache.get(objectName),GameManager.positionX(col), GameManager.positionY(row));
	                }
	                else {
	                    System.out.println("[WARN] Image not found in cache for tile: " + objectName);
	                }
	            }
	        }
	    }
	}
	public void drawDynamicObjects(GraphicsContext gc) {
		for (AnimatedObject obj :  dynamicObjectCache.values()) {
		    //System.out.println("Drawing dynamic object: " + obj.getName() + " at (" + obj.getxPosition() + ", " + obj.getyPosition() + ")");
	        Image frame = obj.getCurrentFrame(); // assume function
	        gc.drawImage(frame,GameManager.positionX(obj.getxPosition()),GameManager.positionY(obj.getyPosition()));
	    }
	}
	public void addDynamicObject() {
	    for (String name : mapData.getDynamicObjectsDetail().keySet()) {
	        DynamicObjectDetail detail = mapData.getDynamicObjectsDetail().get(name);
	        /*System.out.println("Loading dynamic object: " + name);
	        System.out.println("Frames: " + detail.getFrames());
	        System.out.println("X: " + detail.getX());
	        System.out.println("Y: " + detail.getY());*/ 
	        AnimatedObject obj = new AnimatedObject(
	            name,
	            detail.getFrames(),
	            detail.getX(),
	            detail.getY(),
	            detail.isInteractable(),
	            detail.isCollidable()
	        );
	        
	        dynamicObject.add(obj);
	    }
	}

	public boolean isCollision(double targetX, double targetY) {
	    final double epsilon = 1e-6;
	    final int playerWidth = 1;
	    final int playerHeight = 1;

	    int topRow = (int) Math.floor(targetY);
	    int bottomRow = (int) Math.ceil(targetY + playerHeight) - 1;
	    int leftCol = (int) Math.floor(targetX);
	    int rightCol = (int) Math.ceil(targetX + playerWidth) - 1;


	    System.out.println("[DEBUG] Checking collision:");
	    System.out.println(" - LeftCol: " + leftCol + ", RightCol: " + rightCol);
	    System.out.println(" - TopRow: " + topRow + ", BottomRow: " + bottomRow);

	    if (isTileCollidable(leftCol, topRow) ||
	        isTileCollidable(rightCol, topRow) ||
	        isTileCollidable(leftCol, bottomRow) ||
	        isTileCollidable(rightCol, bottomRow)) {
	        return true;
	    }
	    for (AnimatedObject obj : dynamicObject) {
	        int objRow = (int) obj.getyPosition();
	        int objCol = (int) obj.getxPosition();

	        if ((objRow >= topRow && objRow <= bottomRow) && (objCol >= leftCol && objCol <= rightCol)) {
	            if (obj.getIsCollidable()) {
	                System.out.println("[DEBUG] COLLISION DYNAMIC: " + obj.getName());
	                return true;
	            }
	        }
	    }
	    return false;
	}


	public boolean isTileCollidable(int col, int row) {
	    if (row < 0 || row >= objects.size()) return true; // out of bounds → ถือว่าชน
	    if (col < 0 || col >= objects.get(row).size()) return true; // out of bounds → ถือว่าชน

	    String objectName = objects.get(row).get(col);

	    System.out.println("[DEBUG] Static object at (" + row + "," + col + "): " + objectName);

	    if (objectName != null && !objectName.isEmpty()) {
	        StaticObjectDetail detail = staticObjectsDetail.get(objectName);
	        if (detail != null && detail.isCollidable()) {
	            System.out.println("[DEBUG] COLLISION STATIC: " + objectName);
	            return true;
	        }
	    }
	   
	    return false;
	}
	@Override
	public void update(GraphicsContext gc) {
		// TODO Auto-generated method stub
		 for (AnimatedObject obj : dynamicObject) {
		        obj.updateFrame();  //update เพื่อเลื่อน frame animation ไปเรื่อยๆ
		    }
	}

	@Override
	public void render(GraphicsContext gc) {
		drawTiles(gc);
	    drawObjects(gc);
	    drawDynamicObjects(gc);

	}

	@Override
	public void onEnter() {

	}

	@Override
	public void reset() {
		// TODO Auto-generated method stub
		
	}
	
	public static GameScreen getInstance() {
		if(GameScreen.instance == null) {
			GameScreen.instance = new GameScreen();
		}
		return GameScreen.instance;
	}
	
	
}
