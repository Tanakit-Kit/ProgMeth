package gui;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class RecipeCollectionScreen extends BaseSceneScreen {

    private Scene recipeScene;

    public RecipeCollectionScreen() {
        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);

        Label label = new Label("Recipe Collection");
        Button backButton = new Button("Back to Options");
        backButton.setOnAction(e -> SceneManager.switchToOptionMenuScreen());

        layout.getChildren().addAll(label, backButton);
        recipeScene = new Scene(layout, SceneManager.canvaWidth, SceneManager.canvaHeight);
    }

    @Override
    public void onEnter() {
        SceneManager.getPrimaryStage().setScene(recipeScene);
    }

    @Override
    public void render(GraphicsContext gc) {}

    @Override
    public void update(GraphicsContext gc) {}

    @Override
    public void reset() {}
}