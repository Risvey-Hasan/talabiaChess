package Components.Piece.Model;
import Components.Board.Model.Board;
import Components.Colors;

import static Components.staticMethod.*;

class Plus extends Piece {

    public Plus(Colors color, int positionalSquare, boolean isCaptured) {
        super("plus", color, positionalSquare, isCaptured);
    }
    public Plus(Colors color, boolean isCaptured) {
        super("plus", color, isCaptured);
    }

    @Override
    public void getTrajectory(Board board) {

        int currentX = this.getPositionX();
        int currentY = this.getPositionY();

        // Bishop moves diagonally in any direction
        int[][] bishopMoves = {
                {-1, -1}, {-1, 1},
                {1, -1}, {1, 1}
        };

        for (int[] move : bishopMoves) {
            int newX = currentX;
            int newY = currentY;

            // Continue moving diagonally until reaching the board boundaries
            while (true) {
                newX += move[0];
                newY += move[1];

                // Check if the new position is within the board boundaries
                if (isValidSquare(newX, newY, board.getWIDTH(), board.getHEIGHT())) {
                    int newSquareNumber = calculateSquareNumber(newX, newY, board.getWIDTH());
                    decideSqrSelection(board.getSquare(this.getPosSquare()), board.getSquare(newSquareNumber));
                } else {
                    break; // Break if outside the board boundaries
                }
            }
        }
    }
}
