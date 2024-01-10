package Components.Piece.Model.Interfaces;
import Components.Board.Model.Board;
import Components.Colors;

public interface PieceInterface {
    void setName(String pieceName);

    void setColor(Colors color);

    void setPosition(int positionalSquare);

    int getPositionX();

    int getPositionY();

    Colors getColor();

    int getPosSquare();

    void getTrajectory(Board board);
}
