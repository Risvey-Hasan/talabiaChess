package Components.Piece.Model;
import Components.Board.Model.Board;
import java.util.ArrayList;
import static Components.staticMethod.*;

class Plus extends Piece {

    public Plus(String color, int positionalSquare, boolean isCaptured) {
        super("plus", color, positionalSquare, isCaptured);
    }
    public Plus(String color, boolean isCaptured) {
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
                    decideSqrSelection(board.getBoardMap().get(this.getPosSquare()), board.getBoardMap().get(newSquareNumber));
                } else {
                    break; // Break if outside the board boundaries
                }
            }
        }
    }
}
