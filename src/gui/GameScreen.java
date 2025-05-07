package gui;

import java.util.ArrayList;

import javafx.scene.canvas.GraphicsContext;
import logic.GameManager;
import logic.GameObject;

public class GameScreen extends BaseSceneScreen{
	
	// ** TODO Change every field into GameObject Instance which kept in ArrayList<GameOBJECT> ##
	private final ArrayList<GameObject> staticObject = new ArrayList<>();
	private final ArrayList<GameObject> dynamicObject = new ArrayList<>();
	private final String woodenTileURL = "image/basescene/wooden_tile_32x32.png";
    private final String tableURL = "image/basescene/japanese_table_32x32.png";   	
    private final String chairRightURL = "image/basescene/pixel_art_chair_32x32";
    private final String chairLeftURL = "image/basescene/pixel_art_chair_32x32_flipped";
	private final double table1XPos = 2 ;  
	private final double table1YPos = 0;
	private final double table2YPos = 0;
	private final double table2XPos = 12;
	private final double chair1LeftXPos = 1;
	private final double chair1LeftYPos = 0;
	private final double chair2LeftXPos = 11;
	private final double chair2LeftYPos = 0;
	private final double chair1RightXPos = 3;
	private final double chair1RightYPos = 0;
	private final double chair2RightXPos = 13;
	private final double chair2RightYPos = 0;
	
	public static GameScreen instance;
	private GameScreen() {
		super();
	}
	public void addStaticObject() {
		for(double i = 0 ; i < SceneManager.totalHorizontalTiles ; i++) {
			for(double j = 0 ; j < SceneManager.totalVerticalTiles ; j++ ) {
				staticObject.add(new GameObject("Tile",woodenTileURL,i,j));
			}
		}
		staticObject.add(new GameObject("Table1",tableURL,table1XPos,table2YPos));
		staticObject.add(new GameObject("Table2",tableURL,table2XPos,table2YPos));
		staticObject.add(new GameObject("ChairLeft1",chairLeftURL,chair1LeftXPos,chair1LeftYPos));
		staticObject.add(new GameObject("ChairLeft1",chairLeftURL,chair2LeftXPos,chair2LeftYPos));
		staticObject.add(new GameObject("ChairRight1",chairRightURL,chair1RightXPos,chair1RightYPos));
		staticObject.add(new GameObject("ChairRight1",chairRightURL,chair2RightXPos,chair2RightYPos));

		
		
		
	}
	public void addDynamicObject() {
		
	}
	
	@Override
	public void update(GraphicsContext gc) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void render(GraphicsContext gc) {
		// TODO Auto-generated method stub
		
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
