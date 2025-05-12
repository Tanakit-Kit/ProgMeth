package logic;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

import component.Player;
import gui.GameScreen;
import gui.SceneManager;
import interfaces.Cookable;
import menu.Menu;
import menu.MenuFactory;

public class GameManager {
	private static boolean isGameEnded = false;
	private static boolean gameStarted = false;
	private static int score = 0;
	private static int timeLeft = 300;
	
	private static String cookingResult = null;
	
	private static Menu currentOrder;
    private static final Random random = new Random();
    private static boolean orderGenerated = false;

	// === Position Calculators ===
	public static double positionX(double playerXPos) {
		return playerXPos * SceneManager.pixelSize;
	}

	public static double positionY(double playerYPos) {
		return playerYPos * SceneManager.pixelSize + SceneManager.topPadding;
	}

	// === Movement Checker ===
	public static boolean isIllegalMove(double newPlayerXPos, double newPlayerYPos) {
		return GameScreen.getInstance().isCollision(newPlayerXPos, newPlayerYPos);
	}

	// === Game Lifecycle ===
	public static void startGame() {
		if (!gameStarted) {
			resetGame(); // Reset everything on first start
			gameStarted = true;
		}
		SceneManager.switchToGameScreen();
	}

	public static void resetGame() {
		score = 0;
		timeLeft = 300;
		isGameEnded = false;
		gameStarted = false;
		SceneManager.resetGameTimerFlag();
		Player.getInstance().reset();
	}
	
	public static void generateNewOrder() {
	    if (!orderGenerated) {
	        List<String> menuNames = Arrays.asList(
	            "Soup", "SalmonSushi", "TunaSushi", "Ramen", "Omurice", "Pancake", "Bread", "Rice", "FriedPork"
	        );
	        String selected = menuNames.get(new Random().nextInt(menuNames.size()));
	        currentOrder = MenuFactory.createMenu(selected);
	        if(currentOrder instanceof Cookable) {
	        	currentOrder.setName(selected);
	        }
	        System.out.println("[ORDER] New menu generated: " + currentOrder.getName());
	        orderGenerated = true;
	    }
	}
	
	public static Menu getCurrentOrder() {
        return currentOrder;
    }

    // Call this after a dish is served successfully
	public static void onDishServed() {
	    orderGenerated = false;
	    generateNewOrder();
	}

	public static boolean isGameEnded() {
		return isGameEnded;
	}

	public static void setIsGameEnded(boolean isEnded) {
		GameManager.isGameEnded = isEnded;
	}

	public static boolean isGameStarted() {
		return gameStarted;
	}

	public static void setGameStarted(boolean started) {
		GameManager.gameStarted = started;
	}

	// === Timer & Score ===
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
		if (timeLeft > 0) timeLeft--;
	}
	
	public static void setCookingResult(String item) {
	    cookingResult = item;
	}

	public static String getCookingResult() {
	    return cookingResult;
	}

	public static void clearCookingResult() {
	    cookingResult = null;
	}
}
