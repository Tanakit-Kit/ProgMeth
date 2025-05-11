package gui;

import component.Player;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import logic.GameManager;

public class ResultScreen extends BaseSceneScreen {

    private VBox layout;
    private Scene resultScene;
    private Label scoreLabel; 

    public ResultScreen() {
        layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);
        layout.setPrefSize(SceneManager.canvaWidth, SceneManager.canvaHeight);

        Label titleLabel = new Label("Time's Up!");
        titleLabel.setFont(Font.font("Arial", 28));

        scoreLabel = new Label(); 
        scoreLabel.setFont(Font.font("Arial", 20));

        Button returnToMenuButton = new Button("Return to Main Menu");
        returnToMenuButton.setOnAction(e -> {
            SceneManager.switchToMenuScreen();
            GameManager.resetGame();
        });

        Button exitButton = new Button("Exit Game");
        exitButton.setOnAction(e -> {
            Stage stage = SceneManager.getPrimaryStage();
            stage.close();
        });

        layout.getChildren().addAll(titleLabel, scoreLabel, returnToMenuButton, exitButton);
        resultScene = new Scene(layout, SceneManager.canvaWidth, SceneManager.canvaHeight);
    }

    @Override
    public void onEnter() {
        scoreLabel.setText("Final Score: " + GameManager.getScore());
        SceneManager.getPrimaryStage().setScene(resultScene);
    }

    @Override
    public void render(GraphicsContext gc) {
        // No canvas rendering needed
    }

    @Override
    public void update(GraphicsContext gc) {
        // Not used
    }

    @Override
    public void reset() {
        // Optional reset logic
    }
}
