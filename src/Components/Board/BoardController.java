package Components.Board;

import Components.Colors;
import Components.Piece.Piece;
import Components.Piece.PieceController;

import java.util.ArrayList;
import java.util.Map;

public class BoardController {

    static Board board;

    public BoardController() {
        board = null;
    }

    //Generate a new board without placing any pieces on it
    public void generateNewBoard() {
        board = new Board();
    }
    public void generateNewBoard(ArrayList<Piece> pieces){
        board = new Board(pieces);
    }

    public Board getBoard() {
        return board;
    }

    //Generate a new board and place the given pieces (For loading saved game easily)
    public void loadBoard(ArrayList<Piece> pieces) {
        board = new Board(pieces);
    }

    public void insertPieces(ArrayList<Piece> whitePieces, ArrayList<Piece> blackPieces) {
        //Place the white pieces on the board
        for (int i = 0; i < whitePieces.size(); i++) {
            if (!whitePieces.get(i).getIsCaptured()) {
                board.placePiece(whitePieces.get(i), i);
            }
        }

        //Place the black pieces on the board
        int pieceCounter = 0;
        for (int i = board.totalSquares; i > board.totalSquares - blackPieces.size(); i--) {
            if (!blackPieces.get(pieceCounter).getIsCaptured()) {
                board.placePiece(blackPieces.get(pieceCounter), i);
                pieceCounter++;
            }
        }
    }

    public void selectSqr(int sqrNumber) {
//      Set all the squares to it's initial states
        clearBoardSelections();

//      Select the square and highlight the piece trajectory on the board
        Square square = board.getBoardMap().get(sqrNumber);
        if (square.getPiece() != null) {
            board.setSelectedSquare(sqrNumber);
            board.defineTrajectory(square);
        }
    }

    public void movePiece(int originSquare, int targetSquare) {
        board.movePiece(originSquare, targetSquare);
        clearBoardSelections();
    }

    public void twistPieces() {
        Piece whitePlus = null;
        Piece whiteTime = null;
        Piece blackPlus = null;
        Piece blackTime = null;

        //Store the target pieces to switch
        for (Map.Entry<Integer, Square> entry : board.getBoardMap().entrySet()) {
            Piece piece = entry.getValue().getPiece();
            if ((piece.getColor() == Colors.COLOR1) && (piece.getName().equalsIgnoreCase("plus"))) {
                whitePlus = piece;
            }
            if ((piece.getColor() == Colors.COLOR1) && (piece.getName().equalsIgnoreCase("time"))) {
                whiteTime = piece;
            }
            if ((piece.getColor() == Colors.COLOR2) && (piece.getName().equalsIgnoreCase("plus"))) {
                blackPlus = piece;
            }
            if ((piece.getColor() == Colors.COLOR2) && (piece.getName().equalsIgnoreCase("time"))) {
                blackTime = piece;
            }
        }

        //Switch the pieces
        if ((whitePlus != null) && (whiteTime != null)) { //Switch for White Pieces
            board.placePiece(whitePlus, whiteTime.getPosSquare());
            board.placePiece(whiteTime, whitePlus.getPosSquare());
            PieceController.switchPiece(whitePlus, whiteTime);
        }

        if ((blackPlus != null) && (blackTime != null)) { //Switch for Black pieces
            board.placePiece(blackPlus, blackTime.getPosSquare());
            board.placePiece(blackTime, blackPlus.getPosSquare());
            PieceController.switchPiece(blackPlus, blackTime);
        }
    }

    private void clearBoardSelections() {
        board.clearMovables();
        board.clearSelectedSquare();
        board.clearUnderAttacks();
    }

    public static void setSquareMovable(Square square) {
        board.setSquareMovable(square.number);
    }

    public static void setSquareUnderAttack(Square square) {
        board.setSquareUnderAttack(square);
    }
}
