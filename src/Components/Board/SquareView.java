package Components.Board;

import Components.Piece.Piece;
import javafx.event.EventHandler;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;


/**
 * @author KAWSAR
 */
public class SquareView extends StackPane {
    public Square square;
    final int row;
    final int col;
    private final ImageView whiteBg;
    private final ImageView blackBg;
    private final ImageView greenBg;
    private final ImageView redBg;
    private final ImageView emptyBg;

    public SquareView(Square square) {

        whiteBg = new ImageView(SquareBg.WHITE.getImage());
        blackBg = new ImageView(SquareBg.BLACK.getImage());
        this.greenBg = new ImageView(SquareBg.GREEN.getImage());
        this.redBg = new ImageView(SquareBg.RED.getImage());
        this.emptyBg = new ImageView(SquareBg.EMPTY.getImage());

        this.square = square;
        this.row = square.posX;
        this.col = square.posY;
        this.setStyle("-fx-border-color: black;");

        //Set the background as white initially
        if(square.number % 2 == 0) {
            this.getChildren().add(whiteBg);
            this.getChildren().add(emptyBg);
        }
        else {
            this.getChildren().add(blackBg);
            this.getChildren().add(emptyBg);
        }

        //Set the dynamic dimension for each backgrounds
        whiteBg.fitHeightProperty().bind(this.heightProperty());
        whiteBg.fitWidthProperty().bind(this.widthProperty());

        blackBg.fitHeightProperty().bind(this.heightProperty());
        blackBg.fitWidthProperty().bind(this.widthProperty());

        greenBg.fitHeightProperty().bind(this.heightProperty());
        greenBg.fitWidthProperty().bind(this.widthProperty());

        redBg.fitHeightProperty().bind(this.heightProperty());
        redBg.fitWidthProperty().bind(this.widthProperty());

        emptyBg.fitHeightProperty().bind(this.heightProperty());
        emptyBg.fitWidthProperty().bind(this.widthProperty());

        this.setMinHeight(50);
        this.setMinWidth(50);
    }

    protected void setOnAction(EventHandler<MouseEvent> eventEventHandler){
        this.whiteBg.setOnMouseClicked(eventEventHandler);
        this.blackBg.setOnMouseClicked(eventEventHandler);
        this.redBg.setOnMouseClicked(eventEventHandler);
        this.greenBg.setOnMouseClicked(eventEventHandler);
        this.emptyBg.setOnMouseClicked(eventEventHandler);
    }

    protected void addPiece(Piece piece) {
        this.clear();
        piece.view.fitHeightProperty().bind(this.heightProperty());
        piece.view.fitWidthProperty().bind(this.widthProperty());
        if(this.getChildren().size() > 2)
            this.getChildren().remove(2);
        this.getChildren().add(piece.view);
    }

    protected void setMovable() {
        this.getChildren().set(1, greenBg);
    }

    protected void setUnderAttack(){
        this.getChildren().set(1, redBg);
    }

    /**
     * @author KAWSAR
     */
    protected void removePiece(){
        if(this.getChildren().size()> 2) {
            this.getChildren().remove(2);
            this.clear();
        }
    }

    protected void clear() {
        if(this.getChildren().size() >= 2){
            this.getChildren().set(1, emptyBg);
        }
    }

    /**
     * @author KAWSAR
    */
    public void update (){
        if(square.getPiece() == null) {
            removePiece();
        }else {
            addPiece(square.getPiece());
        }
        if(square.getUnderAttack() && square.getMovable()){
            setUnderAttack();
        }else if(square.getMovable() && !square.getUnderAttack()) {
            setMovable();
        }else{
            clear();
        }
    }
}
