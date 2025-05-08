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
	
	private ArrayList<AnimatedObject> dynamicObject = new ArrayList<>();
	private ArrayList<ArrayList<String>> tiles ;
	private ArrayList<ArrayList<String>> objects ;
	private HashMap<String,StaticObjectDetail> staticObjectsDetail ; 
	private HashMap<String, DynamicObjectDetail> dynamicObjectsDetail ; 
	private HashMap<String, Image> staticImageCache = new HashMap<>();
	private HashMap<String, AnimatedObject> dynamicObjectCache = new HashMap<>();
	private MapData mapData;  
	private String hitChecker;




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
	        /*System.out.println("Frames: " + detail.getFrames());
	        System.out.println("Gu wang wa tong nee ja mai false na iSus ");
	        System.out.println("X: " + detail.getX());
	        System.out.println("Y: " + detail.getY());
	        System.out.println("isInteractable" + detail.isInteractable());
	        System.out.println("isCollidable" + detail.isCollidable());*/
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
	        System.out.println("I sus why is false kuy i here ");
	        System.out.println("X: " + detail.getX());
	        System.out.println("Y: " + detail.getY());
	        System.out.println("isInteractable" + detail.isInteractable());
	        System.out.println("isCollidable" + detail.isCollidable());*/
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
	    // ขนาดของ player (1 tile)
	    double playerWidth = 0.9;
	    double playerHeight = 0.9;

	    // hitbox ของ player
	    double playerLeft = targetX;
	    double playerRight = targetX + playerWidth;
	    double playerTop = targetY;
	    double playerBottom = targetY + playerHeight;

	    System.out.println("[DEBUG] Player hitbox: (" + playerLeft + "," + playerTop + ") to (" + playerRight + "," + playerBottom + ")");

	    // 1️⃣ ตรวจ collision กับ STATIC OBJECTS (เช็ค tile ใน map)
	    int leftTile = (int) Math.floor(playerLeft);
	    int rightTile = (int) Math.floor(playerRight);
	    int topTile = (int) Math.floor(playerTop);
	    int bottomTile = (int) Math.floor(playerBottom);
	    for (int row = topTile; row <= bottomTile; row++) {
	        for (int col = leftTile; col <= rightTile; col++) {
	            if (row < 0 || row >= objects.size() || col < 0 || col >= objects.get(row).size()) {
	                // ออกนอกขอบ map → ชน
	                System.out.println("[DEBUG] OUT OF BOUNDS at (" + row + "," + col + ")");
	                return true;
	            }

	            String objectName = objects.get(row).get(col);
	            if (objectName != null && !objectName.isEmpty()) {
	                StaticObjectDetail detail = staticObjectsDetail.get(objectName);
	                //System.out.println(objectName);
	                if (detail != null && detail.isCollidable()) {
	                    // hitbox ของ tile
	                    double objLeft = col;
	                    double objRight = col + 1.0;
	                    double objTop = row;
	                    double objBottom = row + 1.0;

	                    if (playerRight > objLeft && playerLeft < objRight &&
	                        playerBottom > objTop && playerTop < objBottom) {
	                        System.out.println("[DEBUG] COLLISION STATIC at (" + row + "," + col + "): " + objectName);
	                        return true;
	                    }
	                }
	            }
	        }
	    }

	    // 2️⃣ ตรวจ collision กับ DYNAMIC OBJECTS
	    for (AnimatedObject obj : dynamicObject) {
	    	if (!obj.getIsCollidable()) continue; // ถ้า object นี้ไม่ชนได้ → ข้าม

	        // hitbox ของ dynamic object
	        double objLeft = obj.getxPosition();
	        double objRight = obj.getxPosition() + 1.0;
	        double objTop = obj.getyPosition();
	        double objBottom = obj.getyPosition() + 1.0;

	        if (playerRight > objLeft && playerLeft < objRight &&
	            playerBottom > objTop && playerTop < objBottom) {
	            System.out.println("[DEBUG] COLLISION DYNAMIC: " + obj.getName());
	            setHitChecker(obj.getName());
	            System.out.println(getHitChecker());
	            return true;
	        }
	    }
	    setHitChecker(null);
	    System.out.println(getHitChecker());
	    return false; // ไม่ชนอะไรเลย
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
	public String getHitChecker() {
		return hitChecker;
	}
	public void setHitChecker(String hitChecker) {
		this.hitChecker = hitChecker;
	}
	
	
}
