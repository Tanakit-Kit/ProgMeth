package gui;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import logic.GameManager;

public class BaseSceneScreen extends Canvas{
    //field
    private final String woodenTileURL = "image/basescene/wooden_tile_32x32.png";
    private final String tableURL = "image/basescene/japanese_table_32x32.png";
    private final int totalHorizontalTiles = 15 ;
    private final int totalVerticalTiles = 8 ;
    private final int pixelSize = 32 ;
    private final int topPadding = 14 ;
    private final int table1XPos = 2;
    private final int table1YPos = 0;
    private final int table2YPos = 0;
    private final int table2XPos = 12;

    //method
    public  void drawSceneTile(GraphicsContext gc) {
        for(int i = 0; i < totalHorizontalTiles ; i++) {
            for(int j = 0 ; j < totalVerticalTiles; j++) {
                gc.drawImage(new Image(ClassLoader.getSystemResource(woodenTileURL).toString()),pixelSize*i,pixelSize*j + topPadding);
            }
        }
    }

    public void drawSceneTable(GraphicsContext gc) {
        gc.drawImage(new Image(ClassLoader.getSystemResource(tableURL).toString()),GameManager.positionX(table1XPos),GameManager.positionY(table1YPos) + topPadding);
        gc.drawImage(new Image(ClassLoader.getSystemResource(tableURL).toString()),GameManager.positionX(table2XPos),GameManager.positionY(table2YPos) + topPadding);
    }
    public static void drawTextTest(GraphicsContext gc) {

        gc.fillText("Test",100,100);
        Font font= Font.font("Times New Roman",FontWeight.BOLD,36);
        gc.setFont(font);
        gc.setFill(Color.BEIGE);
       

    }
}
