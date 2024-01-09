package Components.Board.Model;
import Components.Piece.Model.Piece;
import static Components.staticMethod.calculatePosX;
import static Components.staticMethod.calculatePosY;

public class Square{
    int number;
    int posX;
    int posY;
    private boolean underAttack = false;
    private boolean movable = false;
    protected Piece piece = null;
    protected Square(int sqrNumber, int boardWidth){
        this.number = sqrNumber;
        this.posX = calculatePosX(sqrNumber, boardWidth);
        this.posY = calculatePosY(sqrNumber, boardWidth);
    }

    public Piece getPiece() {
        return piece;
    }

    public void setMovable(boolean value){
        this.movable = value;
    }

    public void setUnderAttack(boolean value){
        this.underAttack = value;
    }
    boolean getUnderAttack(){
        return this.underAttack;
    }
    boolean getMovable(){
        return this.movable;
    }

    public void setPiece(Piece piece) {
        this.piece = piece;
    }

    public void removePiece(){
        this.piece = null;
    }
}
