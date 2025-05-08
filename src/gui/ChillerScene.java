package gui;

import component.Player;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class ChillerScene extends BaseSceneScreen {

    private final int buttonWidth = 120;
    private final int buttonHeight = 40;
    private final int buttonX = 180;
    private final int noodleY = 60;
    private final int porkY = 120;
    private final int soupY = 180;

    @Override
    public void onEnter() {
        clear();
        render(gc);
        this.setOnMouseClicked(this::handleClick);
    }

    @Override
    public void update(GraphicsContext gc) {
        // Not needed for static selection screen
    }

    @Override
    public void render(GraphicsContext gc) {
        gc.setFill(Color.LIGHTBLUE);
        gc.fillRect(0, 0, getWidth(), getHeight());

        gc.setFont(new Font("Arial", 18));
        gc.setFill(Color.DARKBLUE);
        gc.fillText("Select an Ingredient", 160, 40);

        drawButton(gc, "Noodle", buttonX, noodleY);
        drawButton(gc, "Pork", buttonX, porkY);
        drawButton(gc, "Soup", buttonX, soupY);
    }

    private void drawButton(GraphicsContext gc, String label, int x, int y) {
        gc.setFill(Color.WHITE);
        gc.fillRoundRect(x, y, buttonWidth, buttonHeight, 10, 10);
        gc.setStroke(Color.BLACK);
        gc.strokeRoundRect(x, y, buttonWidth, buttonHeight, 10, 10);

        gc.setFill(Color.BLACK);
        gc.setFont(new Font("Arial", 16));
        gc.fillText(label, x + 30, y + 25);
    }

    private void handleClick(MouseEvent e) {
        double mouseX = e.getX();
        double mouseY = e.getY();

        if (inBounds(mouseX, mouseY, buttonX, noodleY)) {
            Player.getInstance().setHeldItem("Noodle");
        } else if (inBounds(mouseX, mouseY, buttonX, porkY)) {
            Player.getInstance().setHeldItem("Pork");
        } else if (inBounds(mouseX, mouseY, buttonX, soupY)) {
            Player.getInstance().setHeldItem("Soup");
        } else {
            return;
        }

        System.out.println("Picked item: " + Player.getInstance().getHeldItem());
        SceneManager.switchToGameScreen(); // Go back to main game
    }

    private boolean inBounds(double x, double y, int bx, int by) {
        return x >= bx && x <= bx + buttonWidth && y >= by && y <= by + buttonHeight;
    }

    @Override
    public void reset() {
        Player.getInstance().setHeldItem(null);
    }

}
