package Components.Board;

import Components.Piece.Piece;

import static Components.Piece.staticMethod.calculatePosX;
import static Components.Piece.staticMethod.calculatePosY;

public class Square {
    private Piece piece = null;
    int number;
    int posX;
    int posY;
    private boolean underAttack = false;
    private boolean movable = false;
    private boolean selected = false;

    protected Square(int sqrNumber) {
        this.number = sqrNumber;
        this.posX = calculatePosX(sqrNumber);
        this.posY = calculatePosY(sqrNumber);
    }

    public Piece getPiece() {
        return piece;
    }

    public void select() {
        this.selected = true;
    }

    public void deselect() {
        this.selected = false;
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

    boolean getIsSelected() {
        return this.selected;
    }

    public void setMovable(boolean value) {
        this.movable = value;
    }

    public void removePiece() {
        this.piece = null;
    }

    public String toString() {
        return String.format("number:%d, posX:%d, posY:%d, underAttack:%b, movable:%b, selected:%b piece:%s", this.number,
                this.posX, this.posY, this.underAttack, this.movable, this.selected, this.piece);
    }
}
