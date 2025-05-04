package gui;

import component.Player;
import javafx.scene.Scene;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import logic.GameManager;

public class SceneManager {
	//field
    private final static String iconURL = "image/gotcookedicon.png";
    private final static String gameName = "GotCooked!";
	public final static int canvaWidth = 480 ;
    public final static int canvaHeight = 270 ;
    //obj field
    private static Stage primaryStage ;
    private static BaseSceneScreen gameScreen = BaseSceneScreen.getInstance();
    //There are more scene.
    
    //Method
    public static void initialize(Stage stage) {
    	setPrimaryStage(stage);
    	
    	StackPane root = new StackPane();
    	root.getChildren().add(gameScreen); // Change to BaseScreen Later    
    	gameScreen.drawSceneTile(gameScreen.getGraphicsContext2D());
        gameScreen.drawSceneTable(gameScreen.getGraphicsContext2D());

    	Scene baseScene = new Scene(root,canvaWidth,canvaHeight);
    	getPrimaryStage().setScene(baseScene);
        getPrimaryStage().getIcons().add(GameManager.imageLoader(iconURL));
        getPrimaryStage().setTitle(gameName);
        Player.getInstance().render(gameScreen.getGraphicsContext2D());
        getPrimaryStage().show();
    	}
    public static void switchToMenuScreen() {
    	//Do later
    }
    
    //Getter and Setter
    public static void updatePlayerUI(GraphicsContext gc) {
    	
    }
    
	public static Stage getPrimaryStage() {
		return primaryStage;
	}

	public static BaseSceneScreen getGameScreen() {
		return gameScreen;
	}


	public static void setPrimaryStage(Stage primaryStage) {
		SceneManager.primaryStage = primaryStage;
	}
    
}
