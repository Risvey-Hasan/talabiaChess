package Components.Board;

import Components.FileIO;
import Components.Game.Player;
import Components.Piece.Piece;
import Components.Piece.PieceController;
import Components.base.Controller;
import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;
import java.util.ArrayList;


/**
 * @author KAWSAR
 * the main board controller for the whole game
 */

public class BoardController extends Controller<BoardModel, BoardView> {
    private static BoardController instance;
    private Player player1;
    private Player player2;
    public BoardController() {
        super(new BoardModel(), new BoardView());
        instance = this;
    }
    public void setModel(){
        this.view.setModel(this.model);
    }

    public BoardView getView(){
        return this.view;
    }


    public BoardModel getBoard() {
        return model;
    }

    public static BoardController getInstance(){
        return instance;
    }

    //Include the action event for each piece and insert them on the board
    public void insertPlayers(Player player1, Player player2) {
        //Set the players on the board first
        model.setPlayers(player1, player2);
        this.player1 = player1;
        this.player2 = player2;
        //Place the white pieces on the board
        ArrayList<Piece> whitePieces = player1.getAllPieces();
        for (int i = 0; i < whitePieces.size(); i++) {
            Piece whitePiece = whitePieces.get(i);
            EventHandler<MouseEvent> pieceAction = pieceClickedEventHandler(whitePiece);
            if (!whitePiece.getIsCaptured()) {
                PieceController.setOnAction(whitePiece, pieceAction);
                model.placePiece(whitePiece, i);
            }
        }

        //Place the black pieces on the board
        ArrayList<Piece> blackPieces = player2.getAllPieces();
        int pieceCounter = 0;
        for (int i = model.totalSquares; i > model.totalSquares - blackPieces.size(); i--) {
            Piece blackPiece = blackPieces.get(pieceCounter);
            EventHandler<MouseEvent> pieceAction = pieceClickedEventHandler(blackPiece);
            if (!blackPieces.get(pieceCounter).getIsCaptured()) {
                PieceController.setOnAction(blackPiece, pieceAction);
                model.placePiece(blackPieces.get(pieceCounter), i);
                pieceCounter++;
            }
        }
        this.view.update();
        if(player1.turn)
            this.getView().rotate();
    }

    public void saveGame(){
        FileIO.savePlayers(player1, player2);
    }

    public void loadGame(Player player1, Player player2){
        model.setPlayers(player1, player2);
        this.player1 = player1;
        this.player2 = player2;

        ArrayList<Piece> whitePieces = player1.getAllPieces();
        for (Piece whitePiece : whitePieces) {
            EventHandler<MouseEvent> pieceAction = pieceClickedEventHandler(whitePiece);
            if (!whitePiece.getIsCaptured()) {
                PieceController.setOnAction(whitePiece, pieceAction);
                model.placePiece(whitePiece);
            }
        }

        ArrayList<Piece> blackPieces = player2.getAllPieces();
        for (Piece blackPiece : blackPieces) {
            EventHandler<MouseEvent> pieceAction = pieceClickedEventHandler(blackPiece);
            if (!blackPiece.getIsCaptured()) {
                PieceController.setOnAction(blackPiece, pieceAction);
                model.placePiece(blackPiece);
            }
        }
        this.view.update();
        if(player1.turn)
            this.getView().rotate();
    }

    private void select(Piece piece){
        if(player1.turn && piece.getColor().equals(player1.getColor()))
            model.selectPiece(piece.getPosSquare());
        if(player2.turn && piece.getColor().equals(player2.getColor()))
            model.selectPiece(piece.getPosSquare());
        view.update();
    }

    public static void updateLegalMoves(Square square){
        instance.model.addLegalMoves(square);
    }

    public void clearSelections(){
        model.clearMovables();
        model.clearSelectedSquare();
        view.update();
    }

    public void moveTo(int sqrNumber){
        model.movePiece(sqrNumber);
        view.rotate();
        clearSelections();

        //Check for winner
        if(player1.winner)
            view.showWinner(player1.getName());
        if(player2.winner)
            view.showWinner(player2.getName());
    }

    //Board events
    private EventHandler<MouseEvent> pieceClickedEventHandler(Piece piece) {
        return event -> {
            // Handle the click event here
            if (piece.isUnderAttack()) {
                moveTo(piece.getPosSquare());
            } else {
                clearSelections();
                select(piece);
            }
        };
    }

}
