package Components.Piece.Model;
import Components.Piece.Model.Interfaces.pieceInterface;
import Components.Board.Model.Board;
import static Components.staticMethod.*;

public abstract class Piece implements pieceInterface {
    private String name;
    private String color;
    private boolean isCaptured = false;
    private int positionX;
    private int positionY;
    private int posSquare;
    public boolean underAttack = false;
    protected Piece(String name, String color, boolean isCaptured) {
        this.name = name;
        this.color = color;
        this.isCaptured = isCaptured;
        this.positionX = 0;
        this.positionY = 0;
    }

    protected Piece(String name, String color, int posSquare, boolean isCaptured) {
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
    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public void setPosition(int positionalSquare, Board board) {
        this.positionX = calculatePosX(positionalSquare, board.getWIDTH());
        this.positionY = calculatePosX(positionalSquare, board.getWIDTH());
        this.posSquare = positionalSquare;
    }

    protected void setPositionX(int X) {
        this.positionX = X;
    }

    protected void setPositionY(int Y) {
        this.positionY = Y;
    }

    protected void setPosSquare(int square) {
        this.posSquare = square;
    }

    public void setUnderAttack(boolean status){
        this.underAttack = status;
    }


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

    public String getColor() {
        return this.color;
    }

    public String getName() {
        return this.name;
    }

    @Override
    public abstract void getTrajectory(Board board);

}