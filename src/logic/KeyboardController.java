package logic;

import gui.SceneManager;
import javafx.scene.input.KeyCode;

public class KeyboardController {
	//field
	private boolean upPressed = false;
	private boolean downPressed = false;
	private boolean leftPressed = false;
	private boolean rightPressed = false;
	//Constructor
	public KeyboardController() {
		keyboardChecker();
	}
	
	public void keyboardChecker() {
		SceneManager.getGameScreen().setOnKeyPressed(e->{
			switch(e.getCode()) {
			
			case KeyCode.W:
				setUpPressed(true);
				break;
			case KeyCode.S:
				setDownPressed(true);
				break;
			case KeyCode.A:
				setLeftPressed(true);
				break;
			case KeyCode.D:
				setRightPressed(true);
				break;
			default:
				break;
			
			}
		});
		
		SceneManager.getGameScreen().setOnKeyReleased(e->{
			switch(e.getCode()) {
			
			case KeyCode.W:
				setUpPressed(false);
				break;
			case KeyCode.S:
				setDownPressed(false);
				break;
			case KeyCode.A:
				setLeftPressed(false);
				break;
			case KeyCode.D:
				setRightPressed(false);
				break;
			default:
				break;
			
			}
		});
	}

	
	
	//Getter and Setter
	public boolean isUpPressed() {
		return upPressed;
	}

	public boolean isDownPressed() {
		return downPressed;
	}

	public boolean isLeftPressed() {
		return leftPressed;
	}

	public boolean isRightPressed() {
		return rightPressed;
	}

	private void setUpPressed(boolean upPressed) {
		this.upPressed = upPressed;
	}

	private void setDownPressed(boolean downPressed) {
		this.downPressed = downPressed;
	}

	private void setLeftPressed(boolean leftPressed) {
		this.leftPressed = leftPressed;
	}

	private void setRightPressed(boolean rightPressed) {
		this.rightPressed = rightPressed;
	}
	
}
