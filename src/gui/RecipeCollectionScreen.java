package gui;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class RecipeCollectionScreen extends BaseSceneScreen {

    private Scene recipeScene;
    private Image backgroundImage;

    public RecipeCollectionScreen() {
        backgroundImage = SceneManager.imageLoader("image/basescene/pixel_art_kitchen_480x270.png"); // หรือเปลี่ยน path ตามจริง

        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);
        layout.setPrefSize(SceneManager.canvaWidth, SceneManager.canvaHeight);

        Label label = new Label("📖 Recipe Collection");
        label.setFont(Font.font("Arial", 24));

        Button backButton = new Button("Back to Options");
        backButton.setOnAction(e -> SceneManager.switchToOptionMenuScreen());

        layout.getChildren().addAll(label, backButton);

        // สร้าง Canvas วาด background
        Canvas bgCanvas = new Canvas(SceneManager.canvaWidth, SceneManager.canvaHeight);
        GraphicsContext gc = bgCanvas.getGraphicsContext2D();
        gc.drawImage(backgroundImage, 0, 0, SceneManager.canvaWidth, SceneManager.canvaHeight);

        StackPane root = new StackPane();
        root.getChildren().addAll(bgCanvas, layout);

        recipeScene = new Scene(root, SceneManager.canvaWidth, SceneManager.canvaHeight);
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