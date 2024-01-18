package Components.Board;

import Components.BoardDimension;
import Components.Piece.Piece;
import Components.Piece.PieceController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Board {
    private final int WIDTH = BoardDimension.WIDTH.getValue();
    private final int HEIGHT = BoardDimension.HEIGHT.getValue();
    private final Map<Integer, Square> boardMap = new HashMap<>();
    Square selectedSquare = null;
    ArrayList<Square> movableSqrs = new ArrayList<>();
    ArrayList<Square> underAttackSquares = new ArrayList<>();
    ArrayList<Piece> capturedWhitePieces = new ArrayList<>();
    ArrayList<Piece> capturedBlackPieces = new ArrayList<>();
    protected int totalSquares;

    protected Board() {
        for (int i = 0; i < WIDTH * HEIGHT; i++) {
            this.boardMap.put(i, new Square(i));
        }
        totalSquares = (WIDTH * HEIGHT) - 1;
    }

    protected Board(ArrayList<Piece> pieces) {
        for (int i = 0; i < WIDTH * HEIGHT; i++) {
            this.boardMap.put(i, new Square(i));
        }
        for (Piece piece : pieces) {
            if(!piece.getIsCaptured()) {
                boardMap.get(piece.getPosSquare()).setPiece(piece);
            }
        }
        totalSquares = (WIDTH * HEIGHT) - 1;
    }

    void setSelectedSquare(int squareNumber) {
        this.selectedSquare = this.boardMap.get(squareNumber);
        this.selectedSquare.select();
    }

    protected void placePiece(Piece piece, int targetSquare) {
        this.boardMap.get(targetSquare).setPiece(piece);
        PieceController.move(piece, targetSquare);
    }

    protected void movePiece(int originSqrNumber, int targetSqrNumber) {
        Square originSqr = boardMap.get(originSqrNumber);
        Square targetSqr = boardMap.get(targetSqrNumber);

        if (targetSqr.getMovable() && targetSqr.getUnderAttack()) {
            PieceController.capturePiece(originSqr.getPiece(), targetSqr.getPiece());
            removePiece(targetSqrNumber);
            placePiece(originSqr.getPiece(), targetSqrNumber);
            removePiece(originSqrNumber);
        } else if (targetSqr.getMovable()) {
            PieceController.move(originSqr.getPiece(), targetSqrNumber);
            placePiece(originSqr.getPiece(), targetSqrNumber);
            removePiece(originSqrNumber);
        }
    }

    public Square getSquare(int sqrNumber) {
        return this.boardMap.get(sqrNumber);
    }

    protected void setSquareMovable(int sqrNumber) {
        this.boardMap.get(sqrNumber).setMovable(true);
        this.movableSqrs.add(this.boardMap.get(sqrNumber));
    }

    protected void setSquareUnderAttack(Square square) {
        square.setUnderAttack(true);
        this.underAttackSquares.add(square);
    }

    protected Map<Integer, Square> getBoardMap() {
        return this.boardMap;
    }

    protected void removePiece(int squareNumber) {
        this.boardMap.get(squareNumber).removePiece();
    }

    void clearSelectedSquare() {
        if (this.selectedSquare != null)
            this.selectedSquare.deselect();
        this.selectedSquare = null;
    }

    void clearMovables() {
        for (Square square : this.movableSqrs) {
            square.setMovable(false);
        }
        this.movableSqrs.clear();
    }

    void clearUnderAttacks() {
        for (Square square : this.underAttackSquares) {
            square.setUnderAttack(false);
        }
        this.underAttackSquares.clear();
    }

    void defineTrajectory(Square square) {
        PieceController.highlightTrajectory(this.boardMap, square.getPiece());
    }

    public String toString() {
        return this.boardMap.toString();
    }
}
