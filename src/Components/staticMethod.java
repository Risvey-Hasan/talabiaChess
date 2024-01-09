package Components;
import Components.Board.Model.Square;
import Components.Piece.Model.Piece;

//Here goes all the static methods for the game

public class staticMethod {
    public static boolean isValidSquare(int X, int Y, int boardWidth, int boardHeight) {
        return (X >= 0 && X < boardWidth && Y >= 0 && Y < boardHeight);
    }

    public static int calculateSquareNumber(int X, int Y, int boardWidth) {
        return (Y * boardWidth) + X;
    }

    public static int calculatePosX(int squareNumber, int boardWidth){
        return squareNumber % boardWidth;
    }

    public static int calculatePosY(int squareNumber, int boardWidth){
        return squareNumber / boardWidth;
    }
    public static void decideSqrSelection(Square originSquare, Square targetSquare){
        Piece originPiece = originSquare.getPiece();
        Piece targetPiece = targetSquare.getPiece();
        if(targetPiece == null){
            targetSquare.setMovable(true);
            targetSquare.setUnderAttack(false);
        } else if (originPiece.getColor().equalsIgnoreCase(targetPiece.getColor())) {
            targetSquare.setMovable(false);
            targetSquare.setUnderAttack(false);
        }else{
            targetSquare.setMovable(true);
            targetSquare.setUnderAttack(true);
            targetSquare.getPiece().setUnderAttack(true);
        }
    }
}
