package logic;

public class DynamicObjectDetail {
	private String[]  imageFrameURL;
    private double x;
    private double y;
    private boolean interactable;
    private boolean collidable;
    private long frameInterval;

	public String[] getFrames() {
		return imageFrameURL;
	}
	public void setFrames(String[] frames) {
		this.imageFrameURL = frames;
	}
	public double getX() {
		return x;
	}
	public void setX(double x) {
		this.x = x;
	}
	public double getY() {
		return y;
	}
	public void setY(double y) {
		this.y = y;
	}
	public boolean isInteractable() {
		return interactable;
	}
	public void setInteractable(boolean interactable) {
		this.interactable = interactable;
	}
	public boolean isCollidable() {
		return collidable;
	}
	public void setCollidable(boolean collidable) {
		this.collidable = collidable;
	}
	public long getFrameInterval() {
		return frameInterval;
	}
	public void setFrameInterval(long frameInterval) {
		this.frameInterval = frameInterval;
	}
	public String[] getImageFrameURL() {
		return this.imageFrameURL;
	}
    
    
}
