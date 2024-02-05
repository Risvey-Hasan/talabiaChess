package Components.Piece.Type;

import Components.Board.Square;
import Components.Colors;
import Components.Piece.Piece;
import java.util.Map;
import static Components.Piece.staticMethod.*;

/**
 * @author BEEN AFEEF HAMED
 */

public class Plus extends Piece {

    public Plus(Colors color, int positionalSquare, boolean isCaptured) {
        super("plus", color, positionalSquare, isCaptured);
    }

    //Overloaded constructor
    public Plus(Colors color, boolean isCaptured) {
        super("plus", color, isCaptured);
    }

    @Override
    public void getTrajectory(Map<Integer, Square> boardMap) {

        int currentX = this.getPositionX();
        int currentY = this.getPositionY();

        // Plus moves horizontally or vertically along the X and Y axis
        int[][] plusMoves = {
                {-1, 0}, // Move left along the file
                {1, 0},  // Move right along the file
                {0, -1}, // Move up along the rank
                {0, 1}   // Move down along the rank
        };


        for (int[] direction : plusMoves) {
            calculateStraightMoves(currentX, currentY, direction[0], direction[1], boardMap);
        }

    }


    private void calculateStraightMoves(int x, int y, int xDirection, int yDirection, Map<Integer, Square> boardMap) {
        int newX = x + xDirection;
        int newY = y + yDirection;

        while (isValidSquare(newX, newY)) {
            int newSquareNumber = calculateSquareNumber(newX, newY);

            boolean continueSearch = decideMovability(boardMap.get(this.getPosSquare()), boardMap.get(newSquareNumber));
            if (continueSearch) {
                newX += xDirection;
                newY += yDirection;
            } else {
                break;
            }
        }
    }
}
