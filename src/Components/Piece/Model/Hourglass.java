package Components.Piece.Model;
import Components.Board.Model.Board;
import Components.Colors;

import static Components.staticMethod.*;

class Hourglass extends Piece {
    public Hourglass(Colors color, int positionalSquare, boolean isCaptured) {
        super("hg", color, positionalSquare, isCaptured);
    }

    public Hourglass(Colors color, boolean isCaptured) {
        super("hg", color, isCaptured);
    }

    @Override
    public void getTrajectory(Board board) {

        int currentX = this.getPositionX();
        int currentY = this.getPositionY();

        // Knight moves in an L-shape: 2 squares in one direction and 1 square in another direction
        int[][] knightMoves = {
                {-2, -1}, {-2, 1},
                {-1, -2}, {-1, 2},
                {1, -2}, {1, 2},
                {2, -1}, {2, 1}
        };

        for (int[] move : knightMoves) {
            int newX = currentX + move[0];
            int newY = currentY + move[1];

            // Check if the new position is within the board boundaries
            if (isValidSquare(newX, newY, board.getWIDTH(), board.getHEIGHT())) {
                int newSquareNumber = calculateSquareNumber(newX, newY, board.getWIDTH());
                decideSqrSelection(board.getSquare(this.getPosSquare()), board.getSquare(newSquareNumber));
            }
        }
    }
}
