package Components.Piece.Type;

import Components.Board.Square;
import Components.BoardDimension;
import Components.Colors;
import Components.Piece.Piece;

import java.util.Map;

import static Components.Piece.staticMethod.decideSqrSelection;

public class Point extends Piece {
    private int direction = 1;
    private boolean exploded = false;

    //Normal constructor with positional square number included
    public Point(Colors color, int positionalSquare, boolean isCaptured) {
        super("point", color, positionalSquare, isCaptured);
        if (color == Colors.COLOR2) {
            this.direction = -1;
        }
    }

    //Overloaded constructor positional square number excluded
    public Point(Colors color, boolean isCaptured) {
        super("point", color, isCaptured);
        if (color == Colors.COLOR2) {
            this.direction = -1;
        }
    }

    //Reflect the trajectory of the piece on the board upon request
    @Override
    public void getTrajectory(Map<Integer, Square> boardMap) {
        int currentSqr = this.getPosSquare();
        for (int i = 0; i < 2; i++) {
            int newSqr = currentSqr + (BoardDimension.WIDTH.getValue() * this.direction);
            if ((newSqr <= (BoardDimension.WIDTH.getValue() * BoardDimension.HEIGHT.getValue())) && (newSqr >= 0)) {
                boolean continueSearch = decideSqrSelection(boardMap.get(this.getPosSquare()), boardMap.get(newSqr));
                currentSqr = newSqr;
                if (!continueSearch) {
                    break;
                }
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

    public String toString() {
        return String.format("name:%s, color:%s, positionalSquare:%d, isCaptured:%b", this.getName(), this.getColor(), this.getPosSquare(),
                this.isCaptured);
    }
}