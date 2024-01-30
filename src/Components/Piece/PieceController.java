package Components.Piece;

import Components.Board.Square;
import Components.Colors;
import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;
import java.util.ArrayList;
import java.util.Map;


/*
Whenever a piece is moved, it will only affect the piece properties, not the board or square properties
Whenever a piece is captured, its position would be set to -1
*/

/**
 * @author AL BARAA AREFAI
 */

public class PieceController {
    public static ArrayList<Piece> getWhitePieces() {
        return PieceFactory.generatePieces(Colors.WHITE);
    }

    public static ArrayList<Piece> getBlackPieces() {
        return PieceFactory.generatePieces(Colors.BLACK);
    }

    public static void move(Piece piece, int targetSquare) {
        piece.setPosition(targetSquare);
    }

    public static void capturePiece(Piece attacker, Piece victim) {
        if (victim.underAttack) {
            victim.beCaptured();
            move(attacker, victim.getPosSquare());
        }
    }

    public static void switchPosition(Piece from, Piece to) {
        from.setPosition(to.getPosSquare());
    }

    /**
     * @author KAWSAR
     * Switches the piece to the given posiiton
     */
    public static void switchPiece(Piece piece, int pos) {
        move(piece, pos);
    }

    public static void highlightTrajectory(Map<Integer, Square> boardMap, Piece piece) {
        piece.getTrajectory(boardMap);
    }

    public static void setOnAction(Piece piece, EventHandler<MouseEvent> actionOnEvent) {
        piece.view.setOnClick(actionOnEvent);
    }
}
