package logic;

import component.Player;
import javafx.scene.image.Image;

public class GameManager {
	public final static int pixelSize = 32 ;
	private final static int rightBorder = 13;
	private final static int leftBorder = 1;
	private final static int topBorder = 1;
	private final static int buttomBorder = 6;
	public final static int topPadding = 14 ;
	public static boolean isGameEnded = false;
	
	public static double positionX(double playerXPos) {
		return playerXPos * pixelSize;
	}
	public static double positionY(double playerYPos) {
		return playerYPos * pixelSize;
	}
	
	public static Image imageLoader(String url) {
		return new Image(ClassLoader.getSystemResource(url).toString());
	}
	
	public static boolean isIllegalMove(double newPlayerXPos, double newPlayerYPos) {
		if ((newPlayerXPos > positionX(rightBorder) || newPlayerXPos < positionX(leftBorder)) && (newPlayerYPos > positionY(topBorder)+topPadding) || newPlayerYPos < positionY(buttomBorder)) {
			return true;
		}
		return false;
	}
	
	public static boolean isGameEnded() {
        return isGameEnded;
    }
	public static void setIsGameEnded(boolean isGameEnded){
        GameManager.isGameEnded = isGameEnded;
    }
	
	
}
