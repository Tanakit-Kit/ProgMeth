package gui;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import logic.KeyboardController;

public class MainMenuScreen extends BaseSceneScreen{

	double startX = 169;
    double startY = 86;
    double startWidth = 141;
    double startHeight = 18;

    @Override
    public void onEnter() {
    	gc.drawImage(SceneManager.imageLoader("image/basescene/mainMenuScreen.png"),0,0);
    	 this.setOnMouseClicked(e -> {
             double mouseX = e.getX();
             double mouseY = e.getY();

             if (mouseX >= startX && mouseX <= startX + startWidth &&
                 mouseY >= startY && mouseY <= startY + startHeight) {
                 System.out.println("Start button clicked!");
                 logic.GameManager.startGame();
                 
             } 
             else if (mouseX >= 170 && mouseX <= 170 + 140 &&  mouseY >= 180 && mouseY <= 180 + 20) {
            	 System.out.println("Exit button clicked!");
            	 SceneManager.getPrimaryStage().close();
             }
             else 
             {
                 System.out.println("Click outside Start button.");
             }
         });
    	 
    	 this.setOnMouseMoved(e -> {
    	        double mouseX = e.getX();
    	        double mouseY = e.getY();

    	        // Check if the mouse is within the bounds of the start button
    	        if (mouseX >= startX && mouseX <= startX + startWidth &&
    	            mouseY >= startY && mouseY <= startY + startHeight) {
    	            // Change cursor to hand when hovering over the button
    	            this.setCursor(javafx.scene.Cursor.HAND); // Change cursor to hand
    	        } 
    	        else if(mouseX >= 170 && mouseX <= 170 + 140 &&  mouseY >= 180 && mouseY <= 180 + 20) {
    	        	this.setCursor(javafx.scene.Cursor.HAND);
    	        }
    	        else 
    	        {
    	            // Reset cursor to default when mouse is not over the button
    	            this.setCursor(javafx.scene.Cursor.DEFAULT); // Reset to default cursor
    	        }
    	    });
    }

    @Override
    public void update(GraphicsContext gc) {
        // Not needed yet
    }

    @Override
    public void render(GraphicsContext gc) {
       onEnter();
    }

    @Override
    public void reset() {
        // Reset UI state if needed
    }
}
