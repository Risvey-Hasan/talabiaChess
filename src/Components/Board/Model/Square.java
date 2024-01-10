package Components.Board.Model;

import Components.Piece.Model.Piece;

import static Components.staticMethod.calculatePosX;
import static Components.staticMethod.calculatePosY;

public class Square {
    protected Piece piece = null;
    int number;
    int posX;
    int posY;
    private boolean underAttack = false;
    private boolean movable = false;

    protected Square(int sqrNumber, int boardWidth) {
        this.number = sqrNumber;
        this.posX = calculatePosX(sqrNumber, boardWidth);
        this.posY = calculatePosY(sqrNumber, boardWidth);
    }

    public Piece getPiece() {
        return piece;
    }

    public void setPiece(Piece piece) {
        this.piece = piece;
    }

    boolean getUnderAttack() {
        return this.underAttack;
    }

    public void setUnderAttack(boolean value) {
        this.underAttack = value;
    }

    boolean getMovable() {
        return this.movable;
    }

    public void setMovable(boolean value) {
        this.movable = value;
    }

    public void removePiece() {
        this.piece = null;
    }

    public String toString() {
        return String.format("number:%d, posX:%d, posY:%d, underAttack:%b, movable:%b, piece:%s", this.number,
                this.posX, this.posY, this.underAttack, this.movable, this.piece);
    }
}
