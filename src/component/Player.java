package component;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import logic.Direction;
import logic.GameManager;


import java.util.Map;

import Station.Bowl;
import Station.Pot;
import Station.ServingStation;
import gui.GameScreen;
import gui.SceneManager;
import interfaces.Item;

public class Player {
    //Field
	private double playerXPos, playerYPos;
    private final int WIDTH = 32, HEIGHT = 32 , startXPos =  7, startYPos = 3;
    private double speed = 0.1;
    private Image playerImg;
    //Singleton Object
    private static Player instance;
    // Animation states
    private final Map<Direction, Image> animations = Map.of(
        Direction.UP, SceneManager.imageLoader("image/Player/Playerfacingnorth.png"),
        Direction.DOWN,SceneManager.imageLoader("image/Player/Playerfacingsouth.png"),
        Direction.LEFT, SceneManager.imageLoader("image/Player/Playerfacingwest.png"),
        Direction.RIGHT, SceneManager.imageLoader("image/Player/Playerfacingeast.png"));
    private String heldItem = null;
    //Constructor
    private Player() {
    	reset();
    }
    
    
    //Method
    public void move(Direction direction) {
    	double newPlayerXPos = Player.getInstance().getPlayerXPos();
        double newPlayerYPos = Player.getInstance().getPlayerYPos();
        
        	switch (direction) {
            case UP:
                newPlayerYPos -= speed;
                break;
            case DOWN:
            	newPlayerYPos += speed;
                break;
            case LEFT:
            	newPlayerXPos -= speed;
                break;
            case RIGHT:
            	newPlayerXPos += speed;
                break;
        	}
        	System.out.println(GameManager.isIllegalMove(newPlayerXPos, newPlayerYPos));

        if (GameManager.isIllegalMove(newPlayerXPos, newPlayerYPos)) {
            Player.getInstance().setPlayerXPos(newPlayerXPos); 
            Player.getInstance().setPlayerYPos(newPlayerYPos);
            }
        }
    

    public void updateAnimation(Direction direction) {
        if (animations.containsKey(direction)) {
            playerImg = animations.get(direction);
        }
    }

    public void render(GraphicsContext gc) {
    	//GameScreen.getInstance().clear();
        //GameScreen.getInstance().onEnter();
    	gc.drawImage(playerImg, GameManager.positionX(playerXPos),GameManager.positionY(playerYPos), WIDTH, HEIGHT);
    }
    
    public void reset() {
    	setPlayerXPos(startXPos);
        setPlayerYPos(startYPos);
        setSpeed(speed);
        setHeldItem(null);      
        setPlayerImg(getAnimations().get(Direction.DOWN)); // Default animation
        
    }
    //InstanceCheck
    public static Player getInstance() {
    	if(instance == null) {
    		instance = new Player(); // if there are no player instance create new one else return that instance
    	}
    	return instance;
    }
    
    public String getHeldItem() {
        return heldItem;
    }

    public void setHeldItem(String heldItem) {
        this.heldItem = heldItem;
    }

    public boolean isHolding(String item) {
        return heldItem != null && heldItem.equals(item);
    }

    public boolean isEmptyHanded() {
        return heldItem == null;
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


	public Image getPlayerImg() {
		return playerImg;
	}

	public void setPlayerImg(Image playerImg) {
		this.playerImg = playerImg;
	}

	public Map<Direction, Image> getAnimations() {
		return animations;
	}

	

    
    
    
    
 
}