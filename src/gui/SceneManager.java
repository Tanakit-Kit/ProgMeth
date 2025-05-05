package gui;


import component.Player;
import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import logic.Direction;
import logic.GameManager;
import logic.KeyboardController;

public class SceneManager extends Canvas{
	//field
    private final static String iconURL = "image/gotcookedicon.png";
    private final static String gameName = "GotCooked!";
	public final static int canvaWidth = 480 ;
    public final static int canvaHeight = 270 ;
	public final static int topPadding = 14 ;
	public final static int pixelSize = 32 ;
    public final static int totalHorizontalTiles = 15 ;
    public final static int totalVerticalTiles = 8 ;
    //obj field
    public static KeyboardController keyboardChecker;
    private static Stage primaryStage ;
    private static Scene presentScene;
    //There are more scene.
    
    
        
    //Method
    public void initialize(Stage stage) {
    	setPrimaryStage(stage);
    	
    	StackPane root = new StackPane();
    	root.getChildren().add(GameScreen.getInstance()); // Change to BaseScreen Later    
    	GameScreen.getInstance().onEnter();

    	Scene baseScene = new Scene(root,canvaWidth,canvaHeight);
    	setPresentScene(baseScene);
    	
    	getPrimaryStage().setScene(getPresentScene());
        getPrimaryStage().getIcons().add(SceneManager.imageLoader(iconURL));
        getPrimaryStage().setTitle(gameName);
        Player.getInstance().render(GameScreen.getInstance().gc);
        getPrimaryStage().show();
        keyboardChecker = new KeyboardController();
        updatePlayerMove();
    	}
    public static void switchToMenuScreen() {
    	//Do later
    }
    
    public static Image imageLoader(String url) {
		return new Image(ClassLoader.getSystemResource(url).toString());
	}
    
    //Listening to keyboard input
    public static void updatePlayerMove(){
       //Keyboard Updater; using for updating position
    	AnimationTimer timer = new AnimationTimer() {
    	    @Override
    	    public void handle(long now) {
    	        if (GameManager.isGameEnded()) {
    	            this.stop(); // หยุด timer ถ้าเกมจบ
    	            return;
    	        }
    	        if (keyboardChecker.isUpPressed()) {
    	            Player.getInstance().move(Direction.UP);
    	            Player.getInstance().updateAnimation(Direction.UP);
    	            System.out.println("Up");
    	            System.out.println(Player.getInstance().getPlayerYPos());
    	        } else if (keyboardChecker.isDownPressed()) {
    	            Player.getInstance().move(Direction.DOWN);
    	            Player.getInstance().updateAnimation(Direction.DOWN);
    	            System.out.println("Down");
    	            System.out.println(Player.getInstance().getPlayerYPos());
    	        } else if (keyboardChecker.isRightPressed()) {
    	            Player.getInstance().move(Direction.RIGHT);
    	            Player.getInstance().updateAnimation(Direction.RIGHT);
    	            System.out.println("Right");
    	            System.out.println(Player.getInstance().getPlayerXPos());
    	        } else if (keyboardChecker.isLeftPressed()) {
    	            Player.getInstance().move(Direction.LEFT);
    	            Player.getInstance().updateAnimation(Direction.LEFT);
    	            System.out.println("Left");
    	            System.out.println(Player.getInstance().getPlayerXPos());
    	        }

    	        // clearRect หรือ background draw ควรอยู่ที่นี่ด้วยถ้าใช้
    	        Player.getInstance().render(GameScreen.getInstance().gc);
    	    }
    	};
    	timer.start();

    	
    }
    
  //Getter and Setter
	public static Stage getPrimaryStage() {
		return primaryStage;
	}

	public static void setPrimaryStage(Stage primaryStage) {
		SceneManager.primaryStage = primaryStage;
	}
	public static Scene getPresentScene() {
		return presentScene;
	}
	private void setPresentScene(Scene presentScene) {
		SceneManager.presentScene = presentScene;
	}
    
}
