
package Components.Game;
import Components.Board.BoardController;
import Components.Board.BoardView;
import Components.Colors;
import Components.FileIO;
import Components.Piece.Piece;
import Components.Piece.PieceController;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.File;
import java.util.ArrayList;


/**
 * @author KAWSAR
 * The game entry point
 */

public class Game extends Application {
    static Scene root;
    static HomePane homePane;
    BoardView boardView;
    HelpPane helpPane;
    static Stage stage;
    @Override
    public void start(Stage primaryStage){
        System.out.println(new File(System.getProperty("user.dir")).getPath());
        stage = primaryStage;
        homePane = new HomePane();
        this.helpPane = new HelpPane();

        homePane.start.setOnAction(event -> {
            start();
        });

        homePane.resume.setOnAction(event -> {
            resume();
        });

        homePane.help.setOnAction(event -> {
            showHelp();
        });


        root = new Scene(homePane, 1000, 800);
        primaryStage.setScene(root);
        primaryStage.setTitle("Talabia Chess");
        primaryStage.show();
    }

    private void start(){
        Player kawsar = new Player("Player1", Colors.WHITE);
        Player abdullah = new Player("Player2", Colors.BLACK);
        ArrayList<Piece> whitePieces = PieceController.getWhitePieces();
        ArrayList<Piece> blackPieces = PieceController.getBlackPieces();
        kawsar.setAllPieces(whitePieces);
        abdullah.setAllPieces(blackPieces);
        BoardController boardController = new BoardController();
        boardController.setModel();
        boardController.insertPlayers(kawsar, abdullah);
        boardController.loadGame(kawsar, abdullah);

        boardView = boardController.getView();

        boardView.getBoardView().prefHeightProperty().bind(root.heightProperty());
        boardView.getBoardView().prefWidthProperty().bind(root.widthProperty());

        root.setRoot(boardView.getBoardView());
        boardController.getView().rotate();

        stage.setOnCloseRequest(event -> {
            System.out.println("Closing the application...");
            boardController.saveGame();
        });
    }

    private void resume(){
        ArrayList<Player> players = FileIO.loadPlayers();
        Player kawsar = players.get(0);
        Player abdullah = players.get(1);

        BoardController boardController = new BoardController();
        boardController.setModel();

        if(kawsar.winner || abdullah.winner) {
            start();
        }
        else {
            boardController.loadGame(kawsar, abdullah);

            root.setRoot(boardController.getView().getBoardView());

            stage.setOnCloseRequest(event -> {
                System.out.println("Closing the application...");
                boardController.saveGame();
            });
        }
    }

    private void showHelp(){
        root.setRoot(this.helpPane);
        this.helpPane.back.setOnAction(event -> {
            root.setRoot(homePane);
        });
    }

    public static void exitGame(){
        root.setRoot(homePane);
    }


    public static void main(String[] args) {
        launch(args);
    }
}