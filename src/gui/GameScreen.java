package gui;

import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;

import com.google.gson.Gson;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import logic.AnimatedObject;
import logic.GameManager;
import logic.MapData;
import logic.StaticObjectDetail;


public class GameScreen extends BaseSceneScreen{
	
	private final ArrayList<AnimatedObject> dynamicObject = new ArrayList<>();
	private ArrayList<ArrayList<String>> tiles ;
	private ArrayList<ArrayList<String>> objects ;
	private HashMap<String,StaticObjectDetail> staticObjectsDetail ; 
	private HashMap<String,AnimatedObject> dynamicObjectsDetail ; 
	private HashMap<String, Image> imageCache = new HashMap<>();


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
		    MapData mapData = gson.fromJson(reader, MapData.class);
		    this.tiles = mapData.getTiles();
		    this.objects = mapData.getObjects();
		    this.staticObjectsDetail = mapData.getStaticObjectsDetail();
		    
		    System.out.println("Tiles loaded? " + (tiles != null));
		    System.out.println("Objects loaded? " + (objects != null));
		    System.out.println("StaticObjectDetail loaded? " + (staticObjectsDetail != null));
		    
		} catch (IOException e) {
		    e.printStackTrace();
		}
		
	}
	public void preloadImages() {
	    for (String tileName : staticObjectsDetail.keySet()) {
	        StaticObjectDetail detail = staticObjectsDetail.get(tileName);
	        if (detail != null) {
	            String url = detail.getStaticImageURL();
	            Image img = SceneManager.imageLoader(url);
	            imageCache.put(tileName, img);
	        }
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
	                Image image = imageCache.get(tileName);
	                if (image != null) {
	                	gc.drawImage(imageCache.get(tileName),GameManager.positionX(col), GameManager.positionY(row));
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
	            	Image image = imageCache.get(objectName);
	                if (image != null) {
	                	gc.drawImage(imageCache.get(objectName),GameManager.positionX(col), GameManager.positionY(row));
	                }
	                else {
	                    System.out.println("[WARN] Image not found in cache for tile: " + objectName);
	                }
	            }
	        }
	    }
	}
	public void drawDynamicObjects(GraphicsContext gc) {
	   
	}
	public void addDynamicObject() {
		
	}
	
	@Override
	public void update(GraphicsContext gc) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void render(GraphicsContext gc) {
		drawTiles(gc);
	    drawObjects(gc);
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
