package component;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import logic.Direction;
import logic.GameController;
import logic.GameManager;


import java.util.Map;

public class Player {
    //Field
	private double playerXPos, playerYPos;
    private final int WIDTH = 32, HEIGHT = 32 , startXPos =  7, startYPos = 3;
    private double speed = 0.01;
    private Image playerImg;
    private boolean isHoldingItem;
    //Singleton Object
    private static Player instance;
    // Animation states
    private final Map<String, Image> animations = Map.of(
        "UP", GameManager.imageLoader("image/Player/Playerfacingnorth.png"),
        "DOWN",GameManager.imageLoader("image/Player/Playerfacingsouth.png"),
        "LEFT", GameManager.imageLoader("image/Player/Playerfacingwest.png"),
        "RIGHT", GameManager.imageLoader("image/Player/Playerfacingeast.png"));
    
    //Constructor
    public Player() {
    	reset();
    }
    
    
    //Method
    public void move(Direction direction) {
    	double newPlayerXPos = Player.getInstance().getPlayerXPos();
        double newPlayerYPos = Player.getInstance().getPlayerYPos();
        
        	switch (direction) {
            case UP:
                playerYPos -= speed;
                break;
            case DOWN:
            	playerYPos += speed;
                break;
            case LEFT:
                playerXPos -= speed;
                break;
            case RIGHT:
                playerXPos += speed;
                break;
        	}

        if (!GameManager.isIllegalMove(newPlayerXPos, newPlayerYPos)) {
            Player.getInstance().setPlayerXPos(newPlayerXPos); 
            Player.getInstance().setPlayerYPos(newPlayerYPos);
            }
        }
    

    private void updateAnimation(String direction) {
        if (animations.containsKey(direction)) {
            playerImg = animations.get(direction);
        }
    }

    public void render(GraphicsContext gc) {
        gc.drawImage(playerImg, GameManager.positionX(startXPos),GameManager.positionY(startYPos), WIDTH, HEIGHT);
    }
    
    public void reset() {
    	setPlayerXPos(startXPos);
        setPlayerYPos(startYPos);
        setSpeed(speed);
        setHoldingItem(false);        
        setPlayerImg(getAnimations().get("DOWN")); // Default animation
        
    }
    //InstanceCheck
    public static Player getInstance() {
    	if(instance == null) {
    		instance = new Player(); // if there are no player instance create new one else return that instance
    	}
    	return instance;
    }
    
    //getter and setter 

	public double getPlayerXPos() {
		return playerXPos;
	}

	public void setPlayerXPos(double newPlayerXPos) {
		this.playerXPos = newPlayerXPos;
	}

	public double getPlayerYPos() {
		return playerYPos;
	}

	public void setPlayerYPos(double playerYPos) {
		this.playerYPos = playerYPos;
	}

	public double getSpeed() {
		return speed;
	}

	public void setSpeed(double speed) {
		this.speed = speed;
	}

	public boolean isHoldingItem() {
		return isHoldingItem;
	}

	public void setHoldingItem(boolean isHoldingItem) {
		this.isHoldingItem = isHoldingItem;
	}

	public Image getPlayerImg() {
		return playerImg;
	}

	public void setPlayerImg(Image playerImg) {
		this.playerImg = playerImg;
	}

	public Map<String, Image> getAnimations() {
		return animations;
	}

	

    
    
    
    
 
}