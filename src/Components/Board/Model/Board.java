package Components.Board.Model;

import Components.BoardDimension;
import Components.Piece.Model.Piece;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Board {
    int WIDTH = BoardDimension.WIDTH.getValue();
    int HEIGHT = BoardDimension.HEIGHT.getValue();
    private Map<Integer, Square> boardMap = new HashMap<>();
    public int totalSquares;

    public Board() {
        for (int i = 0; i < WIDTH * HEIGHT; i++) {
            this.boardMap.put(i, new Square(i, WIDTH));
        }
        totalSquares = (WIDTH * HEIGHT) - 1;
    }

    public Board(ArrayList<Piece> pieces) {
        for (int i = 0; i < WIDTH * HEIGHT; i++) {
            this.boardMap.put(i, new Square(i, WIDTH));
        }
        for (Piece piece : pieces) {
            boardMap.get(piece.getPosSquare()).setPiece(piece);
        }
        totalSquares = (WIDTH * HEIGHT) - 1;
    }

    public void placePiece(Piece piece, int targetSquare) {
        this.boardMap.get(targetSquare).setPiece(piece);
    }


    public Square getSquare(int sqrNumber) {
        return this.boardMap.get(sqrNumber);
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

    public void removePiece(int squareNumber) {
        this.boardMap.get(squareNumber).removePiece();
    }
}
