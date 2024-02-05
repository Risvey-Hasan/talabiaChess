package Components.Board;
import Components.Piece.Piece;
import static Components.Piece.staticMethod.calculatePosX;
import static Components.Piece.staticMethod.calculatePosY;

/**
 * @author ABDURRAHMAN
 * Each of the board squares are represented through the square and the square carries the pieces
 */
public class Square {
    final int number;
    final int posX;
    final int posY;
    private SquareView view;
    private Piece piece = null;
    private boolean underAttack = false;
    private boolean movable = false;
    private boolean selected = false;

    protected Square(int sqrNumber) {
        this.number = sqrNumber;
        this.posX = calculatePosX(sqrNumber);
        this.posY = calculatePosY(sqrNumber);
        this.view = new SquareView(this);
    }

    public Piece getPiece() {
        return piece;
    }

    public void setPiece(Piece piece) {
        this.piece = piece;
    }

    public void select() {
        this.selected = true;
        this.movable = true;
    }

    public void deselect() {
        this.selected = false;
        this.movable = false;
    }

    boolean getUnderAttack() {
        return this.underAttack;
    }

    public void setUnderAttack(boolean value) {
        this.underAttack = value;
        this.select();
        piece.setUnderAttack(value);
        BoardController.updateLegalMoves(this);
    }

    boolean getMovable() {
        return this.movable;
    }

    public void setMovable(boolean value) {
        this.movable = value;
    }

    boolean getIsSelected() {
        return this.selected;
    }

    public void removePiece() {
        this.piece = null;
    }
    public void updateView(){
        this.view.update();
    }

    public SquareView getView(){
        return this.view;
    }

    public String toString() {
        return String.format("number:%d, posX:%d, posY:%d, underAttack:%b, movable:%b, selected:%b piece:%s", this.number,
                this.posX, this.posY, this.underAttack, this.movable, this.selected, this.piece);
    }
}
