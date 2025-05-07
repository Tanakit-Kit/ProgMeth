package logic;
import javafx.scene.canvas.GraphicsContext;

public class AnimatedObject {
	private String name;
	private String[] imageURL;
	private String staticImageURL;
	private double xPosition;
	private double yPosition;
	private boolean isInteractable;
	private long frameInterval;
	private long lastFrameTime;
	private Boolean isCollidable;

	//For Dynamic Object
	public AnimatedObject(String name,String[] imageFrameURL,Double xPosition,Double yPosition,Boolean isInteractable,Boolean isCollidable){
		setName(name);
		setImageURL(imageFrameURL);
		setxPosition(xPosition);
		setyPosition(yPosition);
		setInteractable(isInteractable());
		setIsCollidable(isCollidable);
	}
	void render(GraphicsContext gc) {
		//do later this will do about updating animation
	}
	
	//Getter and Setter 

	public String getName() {
		return name;
	}
	private void setName(String name) {
		this.name = name;
	}
	public String[] getImageURL() {
		return imageURL;
	}
	private void setImageURL(String[] imageURL) {
		this.imageURL = imageURL;
	}
	public String getStaticImageURL() {
		return staticImageURL;
	}
	private void setStaticImageURL(String staticImageURL) {
		this.staticImageURL = staticImageURL;
	}
	public double getxPosition() {
		return xPosition;
	}
	private void setxPosition(double xPosition) {
		this.xPosition = xPosition;
	}
	public double getyPosition() {
		return yPosition;
	}
	private void setyPosition(double yPosition) {
		this.yPosition = yPosition;
	}
	
	public long getFrameInterval() {
		return frameInterval;
	}
	private void setFrameInterval(long frameInterval) {
		this.frameInterval = frameInterval;
	}
	public long getLastFrameTime() {
		return lastFrameTime;
	}
	private void setLastFrameTime(long lastFrameTime) {
		this.lastFrameTime = lastFrameTime;
	}
	public boolean isInteractable() {
		return isInteractable;
	}
	public void setInteractable(boolean isInteractable) {
		this.isInteractable = isInteractable;
	}
	public Boolean getIsCollidable() {
		return isCollidable;
	}
	public void setIsCollidable(Boolean isCollidable) {
		this.isCollidable = isCollidable;
	}
	
	
	
}
