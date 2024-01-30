package Components.Board;
import javafx.scene.image.Image;
import java.io.File;

/**
 * @author KAWSAR
 * The enumarator for the backgrounds for each squares
 */
public enum SquareBg {
    WHITE("white.png"),
    BLACK("black.png"),
    GREEN("green.png"),
    EMPTY("empty.png"),
    RED("red.png");

    private final Image image;

    SquareBg(String name) {
        this.image = createImage(name);
    }

    private Image createImage(String name){
        String path = new File(System.getProperty("user.dir")).getPath() + "\\assets\\Backgrounds\\" + name;
        return new Image(path);
    }

    public Image getImage() {
        return image;
    }
}

