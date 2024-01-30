package Components.Game;
import Components.Colors;
import Components.Piece.Piece;
import java.io.Serializable;
import java.util.ArrayList;

/**
 * @author KAWSAR
 * Represents the player
 */
public class Player implements Serializable {
    private transient ArrayList<Piece> allPieces = new ArrayList<>();
    private transient ArrayList<Piece> capturedPieces = new ArrayList<>();
    public boolean winner = false;
    private final Colors color;
    private String name;
    public boolean turn = false;
    public Player(String name, Colors color){
        this.name = name;
        this.color = color;
        if(color.equals(Colors.WHITE)){
            this.turn = true;
        }
    }

    public void initiateLists(){
        allPieces = new ArrayList<>();
        capturedPieces = new ArrayList<>();
    }


    public void addPiece(Piece piece){
        this.allPieces.add(piece);
    }

    public void setAllPieces(ArrayList<Piece> pieces) {
        this.allPieces = pieces;
    }

    public void setCapturedPieces(ArrayList<Piece> pieces){
        this.capturedPieces = pieces;
        this.allPieces.addAll(pieces);
    }

    protected ArrayList<Piece> getCapturedPieces() {
        return capturedPieces;
    }
    public void addCapturedPiece(Piece piece){
        this.capturedPieces.add(piece);
        this.allPieces.add(piece);
    }

    public void setWinner(){
        this.winner = true;
    }

    public ArrayList<Piece> getAllPieces(){
        return allPieces;
    }

    public String getName() {
        return name;
    }

    protected void setName(String name) {
        this.name = name;
    }

    protected boolean isTurn() {
        return turn;
    }

    protected void setTurn(boolean turn) {
        this.turn = turn;
    }

    public Colors getColor() {
        return this.color;
    }
}
