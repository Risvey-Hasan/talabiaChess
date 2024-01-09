package Components.Piece.Model;
import Components.Board.Model.Board;
import java.util.ArrayList;
import static Components.staticMethod.*;

class Sun extends Piece {

    public Sun(String color, int positionalSquare, boolean isCaptured) {
        super("sun", color, positionalSquare, isCaptured);
    }

    public Sun(String color, boolean isCaptured) {
        super("sun", color, isCaptured);
    }

    @Override
    public void getTrajectory(Board board) {

        int currentX = this.getPositionX();
        int currentY = this.getPositionY();

        // King can move one square in any direction
        int[][] kingMoves = {
                {-1, -1}, {-1, 0}, {-1, 1},
                {0, -1},{0, 1},
                {1, -1}, {1, 0},  {1, 1}
        };

        for (int[] move : kingMoves) {
            int newX = currentX + move[0];
            int newY = currentY + move[1];

            // Check if the new position is within the board boundaries
            if (isValidSquare(newX, newY, board.getWIDTH(), board.getHEIGHT())) {
                int newSquareNumber = calculateSquareNumber(newX, newY, board.getWIDTH());
                decideSqrSelection(board.getBoardMap().get(this.getPosSquare()), board.getBoardMap().get(newSquareNumber));
            }
        }
    }
}