package logic;

import javafx.scene.canvas.GraphicsContext;

public class GameObject {
	private String name;
	private String[] imageURL;
	private String staticImageURL;
	private double xPosition;
	private double yPosition;
	private boolean interactive;
	private long frameInterval;
	private long lastFrameTime;
	
	//For static Object
	GameObject(String name,String staticImageURL,Double xPosition,Double yPosition){
		setName(name);
		setStaticImageURL(staticImageURL);
		setxPosition(xPosition);
		setyPosition(yPosition);
	}
	//For Dynamic Object
	GameObject(String name,String[] imageFrameURL,Double xPosition,Double yPosition,Boolean Interactive){
		setName(name);
		setImageURL(imageFrameURL);
		setxPosition(xPosition);
		setyPosition(yPosition);
		setInteractive(interactive);
	}
	void render(GraphicsContext gc) {
		//do later this will do about updating animation
	}
	
	//Getter and Setter 

	private String getName() {
		return name;
	}
	private void setName(String name) {
		this.name = name;
	}
	private String[] getImageURL() {
		return imageURL;
	}
	private void setImageURL(String[] imageURL) {
		this.imageURL = imageURL;
	}
	private String getStaticImageURL() {
		return staticImageURL;
	}
	private void setStaticImageURL(String staticImageURL) {
		this.staticImageURL = staticImageURL;
	}
	private double getxPosition() {
		return xPosition;
	}
	private void setxPosition(double xPosition) {
		this.xPosition = xPosition;
	}
	private double getyPosition() {
		return yPosition;
	}
	private void setyPosition(double yPosition) {
		this.yPosition = yPosition;
	}
	private boolean isInteractive() {
		return interactive;
	}
	private void setInteractive(boolean interactive) {
		this.interactive = interactive;
	}
	private long getFrameInterval() {
		return frameInterval;
	}
	private void setFrameInterval(long frameInterval) {
		this.frameInterval = frameInterval;
	}
	private long getLastFrameTime() {
		return lastFrameTime;
	}
	private void setLastFrameTime(long lastFrameTime) {
		this.lastFrameTime = lastFrameTime;
	}
	
	
	
}
