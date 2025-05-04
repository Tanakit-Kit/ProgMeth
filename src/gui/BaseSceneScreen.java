package gui;

import component.Player;
import javafx.application.Platform;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import logic.GameController;
import logic.GameManager;



public class BaseSceneScreen extends Canvas{
    //field
	private static BaseSceneScreen instance = null;
    private final String woodenTileURL = "image/basescene/wooden_tile_32x32.png";
    private final String tableURL = "image/basescene/japanese_table_32x32.png";
    private final int totalHorizontalTiles = 15 ;
    private final int totalVerticalTiles = 8 ;
    private final int table1XPos = 2;
    private final int table1YPos = 0;
    private final int table2YPos = 0;
    private final int table2XPos = 12;
    
    
    
    //Constructor
    private BaseSceneScreen() {
    	this.setWidth(SceneManager.canvaWidth);
    	this.setHeight(SceneManager.canvaHeight);
    	
    }
    
    //method
    public  void drawSceneTile(GraphicsContext gc) {
        for(int i = 0; i < totalHorizontalTiles ; i++) {
            for(int j = 0 ; j < totalVerticalTiles; j++) {
                gc.drawImage(GameManager.imageLoader(woodenTileURL),GameManager.pixelSize*i,GameManager.pixelSize*j + GameManager.topPadding);
            }
        }
    }

    public void drawSceneTable(GraphicsContext gc) {
        gc.drawImage(GameManager.imageLoader(tableURL),GameManager.positionX(table1XPos),GameManager.positionY(table1YPos) + GameManager.topPadding);
        gc.drawImage(GameManager.imageLoader(tableURL),GameManager.positionX(table2XPos),GameManager.positionY(table2YPos) + GameManager.topPadding);
    }
    
    public static BaseSceneScreen getInstance() {
    	if(instance == null) {
    		instance = new BaseSceneScreen();
    	}
    	return instance;
    }
    
    public void update(GraphicsContext gc) {
    	//I will do later this method update canvas to another state in the game . For instance , drawing container object or draw player or wtf everything.
    	
    }
    
    public void reset() {
    	// I will do later this method reset canvas to initial state.
    }
    
    
}
