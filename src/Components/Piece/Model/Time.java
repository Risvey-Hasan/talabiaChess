package Components.Piece.Model;
import Components.Board.Model.Board;
import Components.Colors;

import static Components.staticMethod.*;

class Time extends Piece {

    public Time(Colors color, int positionalSquare, boolean isCaptured) {
        super("time", color, positionalSquare, isCaptured);
    }

    public Time(Colors color, boolean isCaptured) {
        super("time", color, isCaptured);
    }

    @Override
    public void getTrajectory(Board board) {
        int x = this.getPositionX();
        int y = this.getPositionY();

        // Calculate moves in the top-left direction
        calculateDiagonalMoves(x, y, -1, -1, board);

        // Calculate moves in the top-right direction
        calculateDiagonalMoves(x, y, 1, -1, board);

        // Calculate moves in the bottom-left direction
        calculateDiagonalMoves(x, y, -1, 1, board);

        // Calculate moves in the bottom-right direction
        calculateDiagonalMoves(x, y, 1, 1, board);
    }

    private void calculateDiagonalMoves(int x, int y, int xDirection, int yDirection, Board board) {
        int currentX = x + xDirection;
        int currentY = y + yDirection;

        while (isValidSquare(currentX, currentY, board.getWIDTH(), board.getHEIGHT())) {
            int newSquareNumber = calculateSquareNumber(currentX, currentY, board.getWIDTH());
            decideSqrSelection(board.getSquare(this.getPosSquare()), board.getSquare(newSquareNumber));
            currentX += xDirection;
            currentY += yDirection;
        }
    }
}