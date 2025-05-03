package component;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import logic.GameManager;

import java.util.Map;

public class player {
    private double x, y;
    private final double WIDTH = 50, HEIGHT = 51;
    private double speed;
    private boolean isUseSpecialAbility = false;
    private Image playerImg;
    
    // Animation states
    private final Map<String, Image> animations = Map.of(
        "UP", GameManager.imageLoader("res/player_up.png"),
        "DOWN",GameManager.imageLoader("res/player_down.png"),
        "LEFT", GameManager.imageLoader("res/player_left.png"),
        "RIGHT", GameManager.imageLoader("res/player_right.png"));
    

    public void Player(double startX, double startY, double speed) {
        this.x = startX;
        this.y = startY;
        this.speed = speed;
        this.playerImg = animations.get("DOWN"); // Default animation
    }
    

    public void move(KeyCode key) {
        switch (key) {
            case W -> {
            	if(!GameManager.checkIllegalMove(getX(), getY())) {
            		 y -= speed;
                     updateAnimation("UP");
            	}
            }
            case S -> {
            	if(!GameManager.checkIllegalMove(getX(), getY())) {
            		y += speed;
                    updateAnimation("DOWN");
            	}
            }
            case A -> {
            	if(!GameManager.checkIllegalMove(getX(), getY())) {
            		x -= speed;
                    updateAnimation("LEFT");
            	}
            }
            case D -> {
            	if(!GameManager.checkIllegalMove(getX(), getY())) {
            		 x += speed;
                     updateAnimation("RIGHT");
            	}
            }
            default -> {} // No action
        }
    }

    private void updateAnimation(String direction) {
        if (animations.containsKey(direction)) {
            playerImg = animations.get(direction);
        }
    }

    public void render(GraphicsContext gc) {
        gc.drawImage(playerImg, x, y, WIDTH, HEIGHT);
    }

    public double getX() { return x; }
    public double getY() { return y; }
}