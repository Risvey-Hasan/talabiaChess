package Components.Piece.Type;

import Components.Board.Square;
import Components.Colors;
import Components.Piece.Piece;

import java.util.Map;

import static Components.Piece.staticMethod.*;

public class Sun extends Piece {

    public Sun(Colors color, int positionalSquare, boolean isCaptured) {
        super("sun", color, positionalSquare, isCaptured);
    }

    public Sun(Colors color, boolean isCaptured) {
        super("sun", color, isCaptured);
    }

    @Override
    public void getTrajectory(Map<Integer, Square> boardMap) {

        int currentX = this.getPositionX();
        int currentY = this.getPositionY();

        // King can move one square in any direction
        int[][] kingMoves = {
                {-1, -1}, {-1, 0}, {-1, 1},
                {0, -1}, {0, 1},
                {1, -1}, {1, 0}, {1, 1}
        };

        for (int[] move : kingMoves) {
            int newX = currentX + move[0];
            int newY = currentY + move[1];

            // Check if the new position is within the board boundaries
            if (isValidSquare(newX, newY)) {
                int newSquareNumber = calculateSquareNumber(newX, newY);
                boolean continueSearch = decideSqrSelection(boardMap.get(this.getPosSquare()), boardMap.get(newSquareNumber));
                if (!continueSearch) {
                    break;
                }
            }
        }
    }
}