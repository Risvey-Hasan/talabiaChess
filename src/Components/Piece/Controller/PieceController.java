package Components.Piece.Controller;
import Components.Board.Model.Board;
import Components.Colors;
import Components.Piece.Model.Piece;
import Components.Piece.Model.PieceFactory;
import java.util.ArrayList;


/*
Whenever a piece is moved, it will only affect the piece properties, not the board or square properties
Whenever a piece is captured, its position would be set to -1
*/


public class PieceController {
    public static ArrayList<Piece> getWhitePieces(){
        return PieceFactory.generatePieces(Colors.COLOR1);
    }

    public static ArrayList<Piece> getBlackPieces(){
        return PieceFactory.generatePieces(Colors.COLOR2);
    }

    public static void move(Piece piece, int targetSquare){
        piece.setPosition(targetSquare);
    }

    public static void capturePiece(Piece attacker, Piece victim){
        if(victim.underAttack){
            victim.getCaptured();
            move(attacker, victim.getPosSquare());
            victim.setPosSquare(-1);
        }
    }

    public static void switchPiece(Piece plus, Piece time){
        int currentPlusPos = plus.getPosSquare();
        move(plus, time.getPosSquare());
        move(time, currentPlusPos);
    }

    public static void highlightTrajectory(Board board, Piece piece){
        piece.getTrajectory(board);
    }
}
