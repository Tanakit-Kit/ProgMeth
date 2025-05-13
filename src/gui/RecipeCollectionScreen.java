package gui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import menu.MenuRecipe;
import menu.Recipe;

public class RecipeCollectionScreen extends BaseSceneScreen {

    private Scene recipeScene;

    public RecipeCollectionScreen() {
        VBox recipeList = new VBox(10);
        recipeList.setAlignment(Pos.TOP_CENTER);
        recipeList.setPadding(new Insets(20));
        

        for (String menuName : MenuRecipe.ALL_RECIPES.keySet()) {
            Recipe recipe = MenuRecipe.ALL_RECIPES.get(menuName);

            StringBuilder sb = new StringBuilder();
            sb.append(menuName).append(" → ");

            recipe.getIngredients().forEach((ingredient, amount) -> {
                sb.append(amount).append("x ").append(ingredient).append(", ");
            });

            // Remove last comma
            if (sb.length() > 2) {
                sb.setLength(sb.length() - 2);
            }

            sb.append(" [").append(recipe.getContainerUsed().getSimpleName()).append("]");

            Label recipeLabel = new Label(sb.toString());
            recipeList.getChildren().add(recipeLabel);
        }

        Button backButton = new Button("Back to Options");
        backButton.setOnAction(e -> SceneManager.switchToOptionMenuScreen());

        VBox fullLayout = new VBox(20);
        fullLayout.setAlignment(Pos.TOP_CENTER);
        fullLayout.getChildren().addAll(recipeList, backButton);

        ScrollPane scrollPane = new ScrollPane(fullLayout);
        scrollPane.setFitToWidth(true);
        scrollPane.setPannable(true);
           
     // Load background image
        Image bgImage = new Image(ClassLoader.getSystemResource("image/basescene/pixel_art_kitchen_480x270.png").toString());
        ImageView bgView = new ImageView(bgImage);
        bgView.setFitWidth(SceneManager.canvaWidth);
        bgView.setFitHeight(SceneManager.canvaHeight);
        bgView.setPreserveRatio(false); // Stretch to fit

        // StackPane to overlay scroll content on background
        StackPane layeredLayout = new StackPane();
        layeredLayout.getChildren().addAll(bgView, scrollPane);
        scrollPane.setStyle("-fx-background-color: transparent;");
        fullLayout.setStyle("-fx-background-color: transparent;");
        recipeList.setStyle("-fx-background-color: transparent;");

        scrollPane.setBackground(null);
        fullLayout.setBackground(null);
        recipeList.setBackground(null);

        recipeScene = new Scene(layeredLayout, SceneManager.canvaWidth, SceneManager.canvaHeight);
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
