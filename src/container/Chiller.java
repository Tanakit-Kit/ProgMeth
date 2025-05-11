package container;

import component.Player;
import gui.GameScreen;
import gui.SceneManager;
import logic.AnimatedObject;

public class Chiller extends AnimatedObject {

	    public Chiller(String name, String[] imageFrameURL, double x, double y, boolean isInteractable, boolean isCollidable) {
	        super(name, imageFrameURL, x, y, isInteractable, isCollidable);
	    }

	    @Override
	    public void interact() {
	        if (Player.getInstance().getHeldItem() == null) {
	            SceneManager.switchToChillerScene();
	        } else {
	            GameScreen.getInstance().setFeedback("มือ player ไม่ว่าง!");
	        }
	    }
	

}
