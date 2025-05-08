package logic;

import gui.GameScreen;
import gui.SceneManager;

public class GameManager {
	private final static int rightBorder = 13;
	private final static int leftBorder = 1;
	private final static int topBorder = 1;
	private final static int buttomBorder = 6;
	public static boolean isGameEnded = false;
	private static int score = 0;
	private static int timeLeft = 300;
	
	public static double positionX(double playerXPos) {
		return playerXPos * SceneManager.pixelSize;
	}
	public static double positionY(double playerYPos) {
		return playerYPos * SceneManager.pixelSize + SceneManager.topPadding;
	}
	
	public static boolean isIllegalMove(double newPlayerXPos, double newPlayerYPos) {
		return GameScreen.getInstance().isCollision(newPlayerXPos,newPlayerYPos);
	}
	public static void startGame() {
	    //resetGame(); // Optional: resets score, time, etc.
	    SceneManager.switchToGameScreen();
	}
	public static boolean isGameEnded() {
        return isGameEnded;
    }
	public static void setIsGameEnded(boolean isGameEnded){
        GameManager.isGameEnded = isGameEnded;
    }
	public static int getScore() {
	    return score;
	}

	public static void addScore(int value) {
	    score += value;
	}

	public static int getTimeLeft() {
	    return timeLeft;
	}

	

	public static void decrementTime() {
	    timeLeft--;
	}
	
}
