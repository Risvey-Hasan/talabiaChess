package Components.Piece;
import Components.Board.Square;
import Components.Colors;
import java.io.Serializable;
import java.util.Map;
import static Components.Piece.staticMethod.calculatePosX;
import static Components.Piece.staticMethod.calculatePosY;

/**
 * @author KAWSAR
 * The base class for every piece
 */

public abstract class Piece implements Serializable {
    private String name;
    private Colors color;
    protected boolean isCaptured;
    private int positionX;
    private int positionY;
    private int posSquare;
    protected boolean underAttack = false;
    public transient PieceView view;

    protected Piece(String name, Colors color, boolean isCaptured) {
        this.name = name;
        this.color = color;
        this.isCaptured = isCaptured;
        this.positionX = 0;
        this.positionY = 0;
        this.view = new PieceView(this);
    }

    protected Piece(String name, Colors color, int posSquare, boolean isCaptured) {
        this.name = name;
        this.color = color;
        this.isCaptured = isCaptured;
        this.positionX = 0;
        this.positionY = 0;
        this.posSquare = posSquare;
    }

    public void generateView(){
        this.view = new PieceView(this);
    }
    protected void setName(String pieceName) {
        this.name = pieceName;
    }

    protected void setColor(Colors color) {
        this.color = color;
    }

    protected void setPosition(int positionalSquare) {
        this.positionX = calculatePosX(positionalSquare);
        this.positionY = calculatePosY(positionalSquare);
        this.posSquare = positionalSquare;
    }

    //Object property setters
    protected void setPositionX(int X) {
        this.positionX = X;
    }

    protected void setPositionY(int Y) {
        this.positionY = Y;
    }

    protected void setPosSquare(int square) {
        this.posSquare = square;
    }

    public void setUnderAttack(boolean value) {
        this.underAttack = value;
    }
    public boolean isUnderAttack(){
        return this.underAttack;
    }

    //Object property getters
    protected int getPositionX() {
        return this.positionX;
    }

    protected int getPositionY() {
        return this.positionY;
    }

    public int getPosSquare() {
        return this.posSquare;
    }

    public Colors getColor() {
        return this.color;
    }

    public String getName() {
        return this.name;
    }

    protected void beCaptured() {
        this.isCaptured = true;
    }
    /**
     * @author KAWSAR
    */
    public void setCaptured (boolean value){
        this.isCaptured = value;
    }

    public boolean getIsCaptured() {
        return this.isCaptured;
    }

    //Reflect the trajectory including under attack pieces on the board upon request
    protected abstract void getTrajectory(Map<Integer, Square> boardMap);

    public String toString() {
        return String.format("name:%s, color:%s, positionalSquare:%d, isCaptured:%b", this.name, this.color, this.posSquare
        ,this.isCaptured);
    }

}