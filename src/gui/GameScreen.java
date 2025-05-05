package gui;

import javafx.scene.canvas.GraphicsContext;
import logic.GameManager;

public class GameScreen extends BaseSceneScreen{
	private final String woodenTileURL = "image/basescene/wooden_tile_32x32.png";
    private final String tableURL = "image/basescene/japanese_table_32x32.png";   	
	private final int table1XPos = 2;
	private final int table1YPos = 0;
	private final int table2YPos = 0;
	private final int table2XPos = 12;
	public static GameScreen instance;
	private GameScreen() {
		super();
	}
	public void drawSceneTile(GraphicsContext gc) {
        for(int i = 0; i < SceneManager.totalHorizontalTiles ; i++) {
            for(int j = 0 ; j < SceneManager.totalVerticalTiles; j++) {
                gc.drawImage(SceneManager.imageLoader(woodenTileURL),SceneManager.pixelSize*i,SceneManager.pixelSize*j + SceneManager.topPadding);
            }
        }
    }

    public void drawSceneTable(GraphicsContext gc) {
        gc.drawImage(SceneManager.imageLoader(tableURL),GameManager.positionX(table1XPos),GameManager.positionY(table1YPos) + SceneManager.topPadding);
        gc.drawImage(SceneManager.imageLoader(tableURL),GameManager.positionX(table2XPos),GameManager.positionY(table2YPos) + SceneManager.topPadding);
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
		this.drawSceneTile(super.gc);
        this.drawSceneTable(super.gc);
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
