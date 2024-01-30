package Components.Piece.Type;

import Components.Board.Square;
import Components.BoardDimension;
import Components.Colors;
import Components.Piece.Piece;
import javafx.scene.image.Image;
import java.io.File;
import java.util.Map;

import static Components.Piece.staticMethod.decideMovability;

/**
 * @author KAWSAR
 */
public class Point extends Piece {
    private int direction = 1;
    private int movableSqrs = 2;
    private final int boardWidth = BoardDimension.WIDTH.getValue();
    private final int boardHeight = BoardDimension.HEIGHT.getValue();

    //Normal constructor with positional square number included
    public Point(Colors color, int positionalSquare, boolean isCaptured) {
        super("point", color, positionalSquare, isCaptured);
        if (color == Colors.BLACK) {
            this.direction = -1;
        }
    }

    //Overloaded constructor positional square number excluded
    public Point(Colors color, boolean isCaptured) {
        super("point", color, isCaptured);
        if (color == Colors.BLACK) {
            this.direction = -1;
        }
    }

    //Reflect the trajectory of the piece on the board upon request
    @Override
    public void getTrajectory(Map<Integer, Square> boardMap) {
        int currentSqr = this.getPosSquare();
        for (int i = 0; i < movableSqrs; i++) {
            int newSqr = currentSqr + (boardWidth * this.direction);
            if ((newSqr <= (boardWidth * boardHeight)) && (newSqr >= 0)) {
                boolean continueSearch = decideMovability(boardMap.get(this.getPosSquare()), boardMap.get(newSqr));
                currentSqr = newSqr;
                if (!continueSearch) {
                    break;
                }
            }
        }
    }

    @Override
    public void setPosition(int positionalSquare) {
        this.setPositionX(positionalSquare % boardWidth);
        this.setPositionY(positionalSquare / boardWidth);
        this.setPosSquare(positionalSquare);
        if ((this.getPositionY() == 0) || (this.getPositionY() == boardHeight -1)) {
            updateStatus();
        }

    }

    void updateStatus() {
        if ((this.direction > 0) && (this.getColor() == Colors.WHITE) && (this.getPositionY() == boardHeight -1)) {
            this.direction *= -1;
        } else if ((this.direction < 0) && (this.getColor() == Colors.BLACK) && (this.getPositionY() == 0)) {
            this.direction *= -1;
        } else if ((this.direction < 0) && (this.getColor() == Colors.BLACK) && (this.getPositionY() == boardHeight -1)) {
            this.direction *= -1;
        } else if ((this.direction < 0) && (this.getColor() == Colors.WHITE) && (this.getPositionY() == 0)) {
            this.direction *= -1;
        }

        String rootDir = new File(System.getProperty("user.dir")).getPath();
        String color = this.getColor().toString();
        String name = this.getName();
        String localDir = String.format("\\assets\\PieceView\\%s\\", color);
        String imagePath =  rootDir + localDir + name + "reverse.png";
        this.view.setImage(new Image(imagePath));
    }

    public String toString() {
        return String.format("name:%s, color:%s, positionalSquare:%d, isCaptured:%b", this.getName(), this.getColor(), this.getPosSquare(),
                this.isCaptured);
    }
}