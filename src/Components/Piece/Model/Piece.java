package Components.Piece.Model;
import Components.Colors;
import Components.Piece.Model.Interfaces.PieceInterface;
import Components.Board.Model.Board;
import Components.BoardDimension;
import static Components.staticMethod.*;

public abstract class Piece implements PieceInterface {
    private String name;
    private Colors color;
    public boolean isCaptured = false;
    private int positionX;
    private int positionY;
    private int posSquare;
    public boolean underAttack = false;
    protected Piece(String name, Colors color, boolean isCaptured) {
        this.name = name;
        this.color = color;
        this.isCaptured = isCaptured;
        this.positionX = 0;
        this.positionY = 0;
    }

    protected Piece(String name, Colors color, int posSquare, boolean isCaptured) {
        this.name = name;
        this.color = color;
        this.isCaptured = isCaptured;
        this.positionX = 0;
        this.positionY = 0;
        this.posSquare = posSquare;
    }

    @Override
    public void setName(String pieceName) {
        this.name = pieceName;
    }

    @Override
    public void setColor(Colors color) {
        this.color = color;
    }

    @Override
    public void setPosition(int positionalSquare) {
        this.positionX = calculatePosX(positionalSquare, BoardDimension.WIDTH.getValue());
        this.positionY = calculatePosY(positionalSquare, BoardDimension.WIDTH.getValue());
        this.posSquare = positionalSquare;
    }

    //Object property setters
    protected void setPositionX(int X) {
        this.positionX = X;
    }

    protected void setPositionY(int Y) {
        this.positionY = Y;
    }

    public void setPosSquare(int square) {
        this.posSquare = square;
    }

    public void setUnderAttack(boolean status){
        this.underAttack = status;
    }


    //Object property getters
    @Override
    public int getPositionX() {
        return this.positionX;
    }

    @Override
    public int getPositionY() {
        return this.positionY;
    }

    @Override
    public int getPosSquare() {
        return this.posSquare;
    }

    public Colors getColor() {
        return this.color;
    }

    public String getName() {
        return this.name;
    }
    public void getCaptured(){
        this.isCaptured = true;
    }

    //Reflect the trajectory including under attack pieces on the board upon request
    @Override
    public abstract void getTrajectory(Board board);

    public String toString(){
        return String.format("name:%s, color:%s, positionalSquare:%d", this.name, this.color, this.posSquare);
    }

}