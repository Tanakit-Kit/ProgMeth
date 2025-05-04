package gui;

import java.awt.Canvas;

import component.Player;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import logic.GameManager;
import logic.KeyboardController;

public class SceneManager extends Canvas{
	//field
    private final static String iconURL = "image/gotcookedicon.png";
    private final static String gameName = "GotCooked!";
	public final static int canvaWidth = 480 ;
    public final static int canvaHeight = 270 ;
    
    public static KeyboardController keyboard;
    //obj field
    private static Stage primaryStage ;
    private static BaseSceneScreen gameScreen = BaseSceneScreen.getInstance();
    //There are more scene.
    
    //player
    private final static Player player = new Player();
    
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
        
        updatePlayerUI(gameScreen.getGraphicsContext2D());
        
        //กูไม่มั่นใจสร้างไว้ก่อน
        KeyboardController keyboard = GameManager.getKeyboardController();
        
        setUpMove();
    	}
    public static void switchToMenuScreen() {
    	//Do later
    }
    
    //Updating Player Animation
    public static void updatePlayerUI(GraphicsContext gc) {
    	Thread t3 = new Thread(() -> {
    		while(!GameManager.isGameEnded()) {
    			try {
					Thread.sleep(16);
					Platform.runLater(() -> {
					    player.render(gc);
					    System.out.println("Run");
					});
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
            }
    	});
        t3.start();
    }
    
    //Listening to keyboard input
    public static void setUpMove(){
       //Keyboard Updater; using for updating position
    	Thread t2 = new Thread(() -> {
    		while(!GameManager.isGameEnded()) {
    			System.out.println("HEe");
    			try {
    				if(keyboard.isUpPressed()) {
        				System.out.println("Kuy");
        			}
					Thread.sleep(16);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
    		}
    	});
    	t2.start();
    }
    
  //Getter and Setter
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
