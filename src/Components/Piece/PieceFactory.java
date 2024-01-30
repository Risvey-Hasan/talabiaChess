package Components.Piece;
import Components.BoardDimension;
import Components.Colors;
import Components.Piece.Type.*;
import java.util.ArrayList;

/**
 * @author ABDURRAHMAN
 */

public class PieceFactory {

    //Generate and return new pieces
    public static ArrayList<Piece> generatePieces(Colors color) {
        ArrayList<Piece> pieces = new ArrayList<>();

        //Double pieces
        pieces.add(new Plus(color, false));
        pieces.add(new Hourglass(color, false));
        pieces.add(new Time(color, false));

        //Standalone pieces
        pieces.add(new Sun(color, false));

        //Double pieces
        pieces.add(new Time(color, false));
        pieces.add(new Hourglass(color, false));
        pieces.add(new Plus(color, false));

        //Point pieces
        for (int i = 0; i < BoardDimension.WIDTH.getValue(); i++) {
            pieces.add(new Point(color, false));
        }
        return pieces;
    }
}
