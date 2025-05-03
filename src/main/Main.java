package main;

import gui.BaseSceneScreen;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Main extends Application{
    private final String iconURL = "image/gotcookedicon.png";
    private final int canvaWidth = 480 ;
    private final int canvaHeight = 270 ;
    private final Canvas canvas = new Canvas(canvaWidth,canvaHeight);
    private  GraphicsContext gc = canvas.getGraphicsContext2D();

    public static void main(String[] args) {
        launch(args);
    }
    
    @Override
    public void start(Stage primaryStage){
        StackPane root = new StackPane();
        root.getChildren().add(canvas);
        BaseSceneScreen bss = new BaseSceneScreen();
        bss.drawSceneTile(gc);
        bss.drawSceneTable(gc);
        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.setTitle("GotCooked");
        primaryStage.getIcons().add(new Image(ClassLoader.getSystemResource(iconURL).toString()));
        
        primaryStage.show();
    }

}