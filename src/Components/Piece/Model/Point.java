package Components.Piece.Model;
import Components.Board.Model.Board;
import static Components.staticMethod.*;

class Point extends Piece {
    private int direction;
    private boolean exploded = false;

    public Point(String color, int positionalSquare, boolean isCaptured, int direction) {
        super("point", color, positionalSquare, isCaptured);
        this.direction = direction;
    }

    public Point(String color, boolean isCaptured, int direction) {
        super("point", color, isCaptured);
        this.direction = direction;
    }

    @Override
    public void getTrajectory(Board board) {
        for (int i = 0; i < 2; i++) {
            int newSqr = this.getPosSquare() + (board.getWIDTH() * this.direction);
            if ((newSqr <= (board.getWIDTH() * board.getHEIGHT())) && (newSqr >= 0)) {
                decideSqrSelection(board.getBoardMap().get(this.getPosSquare()), board.getBoardMap().get(this.getPosSquare()));
            }
        }
    }

    @Override
    public void setPosition(int positionalSquare, Board board) {
        this.setPositionX(positionalSquare % board.getWIDTH());
        this.setPositionY(positionalSquare / board.getWIDTH());
        this.setPosSquare(positionalSquare);
        if ((this.getPositionY() == 0) || (this.getPositionY() == board.getHEIGHT())) {
            updateStatus(board);
        }
    }

    void updateStatus(Board board) {
        if ((this.direction > 0) && (this.getColor().equalsIgnoreCase("WHITE")) && (this.getPositionY() == board.getHEIGHT())) {
            this.exploded = true;
            board.removePiece(this.getPosSquare());
        } else if ((this.direction < 0) && (this.getColor().equalsIgnoreCase("BLACK")) && (this.getPositionY() == 0)) {
            this.exploded = true;
            board.removePiece(this.getPosSquare());
        } else { //Toggle direction
            this.direction *= -1;
        }
    }

    public boolean getExplosion() {
        return this.exploded;
    }
}