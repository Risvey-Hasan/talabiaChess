package Components.Board;

import Components.base.View;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.transform.Rotate;
import java.util.Map;
import java.util.Optional;
import static Components.Game.Game.exitGame;


/**
 * @author AL BARAA
 *
 */
public class BoardView extends View<BoardModel> {
    private final GridPane gridPane;
    private final Pane mainPane;

    public BoardView() {
        gridPane = new GridPane();
        mainPane = new Pane(gridPane);
    }

    /**
     * @author KAWSAR
     * Sets the model for the boardview class and creates the grids including the squares
    */
    @Override
    public void setModel (BoardModel model){
        super.setModel(model);

        Map<Integer, Square> boardMap = this.model.getBoardMap();
        for (int i = 0; i < boardMap.size(); i++) {
            SquareView squareView = boardMap.get(i).getView();
            squareView.setOnAction(sqrClickedEvent(boardMap.get(i)));
            squareView.update();
            this.gridPane.add(squareView, squareView.row, squareView.col);
            this.gridPane.setStyle("-fx-border-color: #000000");
        }
        gridPane.prefHeightProperty().bind(mainPane.heightProperty());
        gridPane.prefWidthProperty().bind(mainPane.widthProperty());
    }

    public void rotate() {
        Rotate rotate = new Rotate(180, mainPane.getWidth() / 2, mainPane.getHeight() / 2, 0, Rotate.Z_AXIS);
        mainPane.getTransforms().add(rotate);
    }

    /**
     * @author KAWSAR
     * Updates the square views only whereever needed
    */
    public void update (){
        Map<Integer, Square> boardMap = this.model.getBoardMap();
        for (int i = 0; i < boardMap.size(); i++) {
            boardMap.get(i).updateView();
        }
    }

    private EventHandler<MouseEvent> sqrClickedEvent(Square square) {
        return event -> {
            // Handle the click event here
            if (square.getMovable()) {
                BoardController.getInstance().moveTo(square.number);
                BoardController.getInstance().clearSelections();
            } else {
                BoardController.getInstance().clearSelections();
            }
        };
    }

    /**
     * @author KAWSAR
    */
    public void showWinner (String playerName){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Congratulations!");
        alert.setHeaderText(playerName + " won the game.");
        alert.setContentText("Click to exit!");

        // Add a custom "OK" button and handle its action
        ButtonType okButton = new ButtonType("OK");
        alert.getButtonTypes().setAll(okButton);

        // Set up event handling for the "OK" button
        alert.setOnCloseRequest(event -> {
            if (alert.getResult() == okButton) {
                // Perform your desired actions here
                exitGame();
            }
        });

        // Show the alert and wait for user input
        Optional<ButtonType> result = alert.showAndWait();
    }

    /**
     * @author KAWSAR
    */
    public Pane getBoardView(){
        return this.mainPane;
    }
}
