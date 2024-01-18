package Components.Piece;

import Components.Board.BoardController;
import Components.Board.Square;
import Components.BoardDimension;

//Here goes all the static methods for the pieces

public class staticMethod {
    static int boardWidth = BoardDimension.WIDTH.getValue();
    static int boardHeight = BoardDimension.HEIGHT.getValue();

    public static boolean isValidSquare(int X, int Y) {
        return (X >= 0 && X < boardWidth && Y >= 0 && Y < boardHeight);
    }

    public static int calculateSquareNumber(int X, int Y) {
        return (Y * boardWidth) + X;
    }

    public static int calculatePosX(int squareNumber) {
        return squareNumber % boardWidth;
    }

    public static int calculatePosY(int squareNumber) {
        return squareNumber / boardWidth;
    }

    public static boolean decideSqrSelection(Square originSquare, Square targetSquare) {
        Piece originPiece = originSquare.getPiece();
        Piece targetPiece = targetSquare.getPiece();
        if (targetPiece == null) {
            BoardController.setSquareMovable(targetSquare);
            return true;
        } else if (originPiece.getColor() == (targetPiece.getColor())) {
            return false;
        } else {
            BoardController.setSquareMovable(targetSquare);
            BoardController.setSquareUnderAttack(targetSquare);
            targetSquare.getPiece().setUnderAttack(true);
            return false;
        }
    }
}
