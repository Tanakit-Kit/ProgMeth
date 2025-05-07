package gui;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;



public abstract class BaseSceneScreen extends Canvas{
    //Constructor
	protected GraphicsContext gc = getGraphicsContext2D();
	protected boolean isActive = false;
    public BaseSceneScreen() {
    	this.setWidth(SceneManager.canvaWidth);
    	this.setHeight(SceneManager.canvaHeight); 
    }
    
    //method
 
    public abstract void update(GraphicsContext gc);
    
    public abstract void render(GraphicsContext gc);
    
    public abstract void onEnter();
    
    public abstract void reset();
    
    public void clear() {
        gc.clearRect(0, 0, getWidth(), getHeight());
    }
    
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { this.isActive = active; }
    
}
