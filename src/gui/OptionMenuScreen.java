package gui;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import logic.SoundManager;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.control.ComboBox;

public class OptionMenuScreen extends BaseSceneScreen {
	private Image backgroundImage;
    private Scene optionScene;
    
    public OptionMenuScreen() {
        backgroundImage = SceneManager.imageLoader("image/basescene/pixel_art_kitchen_480x270.png"); 
        StackPane root = new StackPane();

        Canvas canvas = new Canvas(SceneManager.canvaWidth, SceneManager.canvaHeight);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.drawImage(backgroundImage, 0, 0, SceneManager.canvaWidth, SceneManager.canvaHeight);

        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);
        layout.setPrefSize(SceneManager.canvaWidth, SceneManager.canvaHeight);

        Label resolutionLabel = new Label("Select Resolution:");
        ComboBox<String> resolutionCombo = new ComboBox<>();
        resolutionCombo.getItems().addAll(
            "480 x 270",   // low
            "960 x 540",   // medium
            "1280 x 720"   // high
        );
        resolutionCombo.setValue("480 x 270"); // Default value

        Button applyButton = new Button("Apply Resolution");
        applyButton.setOnAction(e -> {
            String selected = resolutionCombo.getValue();
            String[] dims = selected.split(" x ");
            int width = Integer.parseInt(dims[0]);
            int height = Integer.parseInt(dims[1]);
            SceneManager.canvaWidth = width;
            SceneManager.canvaHeight = height;

            Stage stage = SceneManager.getPrimaryStage();
            stage.setWidth(width);
            stage.setHeight(height);
            stage.centerOnScreen();
        });

        Button recipeButton = new Button("View Recipe Collection");
        recipeButton.setOnAction(e -> SceneManager.switchToRecipeCollectionScreen());

        Button backButton = new Button("Back to Main Menu");
        backButton.setOnAction(e -> {
        	SceneManager.switchToMenuScreen();
        	
        });
        

        layout.getChildren().addAll(
            resolutionLabel, resolutionCombo, applyButton,
            recipeButton, backButton
        );
        root.getChildren().addAll(canvas, layout);

        optionScene = new Scene(root);
    }

    @Override
    public void onEnter() {
        SceneManager.getPrimaryStage().setScene(optionScene);
    }

    @Override
    public void render(GraphicsContext gc) {
    }

    @Override
    public void update(GraphicsContext gc) {}

    @Override
    public void reset() {}
}