package Components.Game;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import java.io.File;

/**
 * @author BEEN AFEEF HAMAD
 */
class HelpPane extends StackPane{
    public Button back;

    public HelpPane() {
        // Load background image
        Image backgroundImage = new Image(new File(System.getProperty("user.dir")).getPath() + "\\assets\\Backgrounds\\help.jpg");
        BackgroundSize backgroundSize = new BackgroundSize(1.0, 1.0, true, true, false, false);
        BackgroundImage background = new BackgroundImage(backgroundImage, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, backgroundSize);
        this.setBackground(new Background(background));

        // Create buttons
        this.back = createButtonWithImage();


        // Create a VBox to position buttons vertically
        VBox buttonBox = new VBox(10); // 10px spacing between buttons
        buttonBox.setAlignment(Pos.TOP_RIGHT);
        buttonBox.setPadding(new Insets(10));

        // Add buttons to the VBox
        buttonBox.getChildren().addAll(back);


        // Add buttons to the StackPane
        getChildren().addAll(buttonBox);

    }
    protected static Button createButtonWithImage() {
        String imagePath = new File(System.getProperty("user.dir")).getPath() + "\\assets\\Buttons\\" + "back.jpg";
        Image image = new Image(imagePath, 200, 100, false, true);
        ImageView imageView = new ImageView(image);
        Button button = new Button("", imageView);
        button.setStyle("-fx-background-color: transparent;"); // Set background color to transparent
        return button;
    }
}