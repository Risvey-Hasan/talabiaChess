package Components.Piece.Model.Interfaces;
import Components.Board.Model.Board;

public interface pieceInterface {
    void setName(String pieceName);

    void setColor(String color);

    void setPosition(int positionalSquare, Board board);

    int getPositionX();

    int getPositionY();

    String getColor();

    int getPosSquare();

    void getTrajectory(Board board);
}
