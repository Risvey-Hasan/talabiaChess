package Components.Piece.Model;
import Components.Board.Model.Board;
import Components.Colors;
import Components.BoardDimension;

import static Components.staticMethod.*;

class Point extends Piece {
    private int direction = 1;
    private boolean exploded = false;

    //Normal constructor with positional square number included
    public Point(Colors color, int positionalSquare, boolean isCaptured, int direction) {
        super("point", color, positionalSquare, isCaptured);
        this.direction = direction;
    }

    //Overloaded constructor without positional square number excluded
    public Point(Colors color, boolean isCaptured) {
        super("point", color, isCaptured);
    }

    //Reflect the trajectory of the piece on the board upon request
    @Override
    public void getTrajectory(Board board) {
        for (int i = 0; i < 2; i++) {
            int newSqr = this.getPosSquare() + (board.getWIDTH() * this.direction);
            if ((newSqr <= (board.getWIDTH() * board.getHEIGHT())) && (newSqr >= 0)) {
                decideSqrSelection(board.getSquare(this.getPosSquare()), board.getSquare(newSqr));
            }
        }
    }

    @Override
    public void setPosition(int positionalSquare) {
        this.setPositionX(positionalSquare % BoardDimension.WIDTH.getValue());
        this.setPositionY(positionalSquare / BoardDimension.WIDTH.getValue());
        this.setPosSquare(positionalSquare);
        if ((this.getPositionY() == 0) || (this.getPositionY() == BoardDimension.HEIGHT.getValue())) {
            updateStatus();
        }
    }

    void updateStatus() {
        if ((this.direction > 0) && (this.getColor() == Colors.COLOR1) && (this.getPositionY() == BoardDimension.HEIGHT.getValue())) {
            this.exploded = true;
        } else if ((this.direction < 0) && (this.getColor() == Colors.COLOR2) && (this.getPositionY() == 0)) {
            this.exploded = true;
        } else { //Toggle direction
            this.direction *= -1;
        }
    }

    public boolean getExplosion() {
        return this.exploded;
    }
}