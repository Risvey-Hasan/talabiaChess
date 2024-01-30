package Components.Piece.Type;

import Components.Board.Square;
import Components.Colors;
import Components.Piece.Piece;

import java.util.Map;

import static Components.Piece.staticMethod.*;

/**
 * @author BARAA
 */
public class Time extends Piece {

    public Time(Colors color, int positionalSquare, boolean isCaptured) {
        super("time", color, positionalSquare, isCaptured);
    }

    public Time(Colors color, boolean isCaptured) {
        super("time", color, isCaptured);
    }

    @Override
    public void getTrajectory(Map<Integer, Square> boardMap) {

        int currentX = this.getPositionX();
        int currentY = this.getPositionY();

        // Time moves diagonally along the X and Y axis
        int[][] timeMoves = {
                {-1, -1}, {-1, 1},
                {1, -1}, {1, 1}
        };


        for (int[] move : timeMoves) {
            calculateDiagonalMoves(currentX, currentY, move[0], move[1], boardMap);
        }

    }

    private void calculateDiagonalMoves(int x, int y, int xDirection, int yDirection, Map<Integer, Square> boardMap) {
        int currentX = x + xDirection;
        int currentY = y + yDirection;

        while (isValidSquare(currentX, currentY)) {

            int newSquareNumber = calculateSquareNumber(currentX, currentY);

            boolean continueSearch = decideMovability(boardMap.get(this.getPosSquare()), boardMap.get(newSquareNumber));
            if (continueSearch) {
                currentX += xDirection;
                currentY += yDirection;
            } else {
                break;
            }

        }
    }
}