package logic;

import javafx.scene.image.Image;

public class GameManager {
	private final static int pixelSize = 32 ;
	private final static int rightBorder = 13;
	private final static int leftBorder = 1;
	private final static int topBorder = 1;
	private final static int buttomBorder = 6;
	public final static int topPadding = 14 ;
	
	public static int positionX(int xPos) {
		return xPos * pixelSize;
	}
	public static int positionY(int yPos) {
		return yPos * pixelSize;
	}
	
	public static Image imageLoader(String url) {
		return new Image(ClassLoader.getSystemResource(url).toString());
	}
	
	public static boolean checkIllegalMove(double playerXPos, double playerYPos) {
		
		if ((playerXPos > positionX(rightBorder) || playerXPos < positionX(leftBorder)) && (playerYPos > positionY(topBorder)+topPadding) || playerYPos < positionY(buttomBorder)) {
			return true;
		}
		return false;
	}
}
