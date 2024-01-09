package Components.Board.Model;
import Components.Piece.Model.Piece;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import static Components.staticMethod.*;

public class Board{
    private Map<Integer, Square> boardMap = new HashMap<>();
    private ArrayList<Piece> underAttackSqrs = new ArrayList<>();
    private final int  WIDTH;
    private final int HEIGHT;

    public Board(int width, int height){
        this.WIDTH = width;
        this.HEIGHT = height;
        for(int i = 0; i < WIDTH * HEIGHT; i++){
            this.boardMap.put(i, new Square(i, WIDTH));
        }
    }

    public Board(int width, int height, ArrayList<Piece> pieces){
        this.WIDTH = width;
        this.HEIGHT = height;
        for(int i = 0; i < WIDTH * HEIGHT; i++){
            this.boardMap.put(i, new Square(i, WIDTH));
        }
        for(Piece piece: pieces){
            boardMap.get(piece.getPosSquare()).setPiece(piece);
        }
    }


    public Map<Integer, Square> getBoardMap() {
        return this.boardMap;
    }

    public int getWIDTH() {
        return WIDTH;
    }

    public int getHEIGHT() {
        return HEIGHT;
    }

    public void removePiece(int squareNumber){
        this.boardMap.get(squareNumber).removePiece();
    }

    void capture(Square square){

    }
}
