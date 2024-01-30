package Components.Piece;
import javafx.event.EventHandler;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import java.io.File;

/**
 * @author AL BARAA AREFAI
 *
 */
public class PieceView extends ImageView {
    Image image;
    Piece piece;
    public PieceView(Piece piece) {
        this.piece = piece;

        //Figure out the image path
        String rootDir = new File(System.getProperty("user.dir")).getPath();
        String color = piece.getColor().toString();
        String name = piece.getName();
        String localDir = String.format("\\assets\\PieceView\\%s\\", color);
        String imagePath =  rootDir + localDir + name + ".png";

        // Load the image
        image = new Image(imagePath);

        // Create an ImageView with the image
        this.setImage(image);

        this.setMouseTransparent(false);

        // Image view size
        this.setFitWidth(50); // Set your preferred width
        this.setFitHeight(50); // Set your preferred height
    }

    //Set on mouse click event
    public void setOnClick(EventHandler<MouseEvent> action){
        this.setOnMouseClicked(action);
    }
}
