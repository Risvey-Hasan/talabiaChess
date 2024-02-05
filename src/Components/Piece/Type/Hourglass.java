package Components.Piece.Type;

import Components.Board.Square;
import Components.Colors;
import Components.Piece.Piece;
import java.util.Map;
import static Components.Piece.staticMethod.*;


/**
 * @author ABDURRAHMAN
 */

public class Hourglass extends Piece {
    public Hourglass(Colors color, int positionalSquare, boolean isCaptured) {
        super("hg", color, positionalSquare, isCaptured);
    }

    //Overloaded constructor
    public Hourglass(Colors color, boolean isCaptured) {
        super("hg", color, isCaptured);
    }

    @Override
    public void getTrajectory(Map<Integer, Square> boardMap) {

        int currentX = this.getPositionX();
        int currentY = this.getPositionY();

        // Hourglass moves in an L-shape: 2 squares in one direction and 1 square in another direction
        int[][] knightMoves = {
                {-2, -1}, {-2, 1},
                {-1, -2}, {-1, 2},
                {1, -2}, {1, 2},
                {2, -1}, {2, 1}
        };

        for (int[] direction : knightMoves) {
            int newX = currentX + direction[0];
            int newY = currentY + direction[1];

            // Check if the new position is within the board boundaries and there is no piece to block
            if (isValidSquare(newX, newY)) {
                int newSquareNumber = calculateSquareNumber(newX, newY);
                decideMovability(boardMap.get(this.getPosSquare()), boardMap.get(newSquareNumber));
            }
        }
    }
}
