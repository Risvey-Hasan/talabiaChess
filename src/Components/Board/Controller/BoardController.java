package Components.Board.Controller;

import Components.Board.Model.Board;
import Components.Board.Model.Square;
import Components.Colors;
import Components.Piece.Controller.PieceController;
import Components.Piece.Model.Piece;

import java.util.ArrayList;
import java.util.Map;

/*
Board controller will move a piece from one square to another
Piece controller will change the positional square number for the piece
So the Board controller needs to call the piece controller to complete the movement of a piece.
*/

public class BoardController {
    //Generate a new board without placing any pieces on it
    public static Board generateNewBoard() {
        return new Board();
    }

    //Generate a new board and place the given pieces (For loading saved game easily)
    public static Board loadBoard(ArrayList<Piece> pieces) {
        return new Board(pieces);
    }

    public static void insertPieces(Board board, ArrayList<Piece> whitePieces, ArrayList<Piece> blackPieces) {
        //Place the white pieces on the board
        for (int i = 0; i < whitePieces.size(); i++) {
            if (!whitePieces.get(i).isCaptured) {
                board.placePiece(whitePieces.get(i), i);
                PieceController.move(whitePieces.get(i), i);
            }
        }

        //Place the black pieces on the board
        int pieceCounter = 0;
        for (int i = board.totalSquares; i > board.totalSquares - blackPieces.size(); i--) {
            if (!blackPieces.get(pieceCounter).isCaptured) {
                board.placePiece(blackPieces.get(pieceCounter), i);
                PieceController.move(blackPieces.get(pieceCounter), i);
                pieceCounter++;
            }
        }
    }

    public static void movePiece(Board board, int originSquare, int targetSquare) {
        PieceController.move(board.getSquare(originSquare).getPiece(), targetSquare);
        board.placePiece(board.getSquare(originSquare).getPiece(), targetSquare);
        board.removePiece(originSquare);
    }

    public static void twistPieces(Board board) {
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
        if ((whitePlus != null) && (whiteTime != null)) {
            board.placePiece(whitePlus, whiteTime.getPosSquare());
            board.placePiece(whiteTime, whitePlus.getPosSquare());
            PieceController.switchPiece(whitePlus, whiteTime);
        }

        if ((blackPlus != null) && (blackTime != null)) {
            board.placePiece(blackPlus, blackTime.getPosSquare());
            board.placePiece(blackTime, blackPlus.getPosSquare());
            PieceController.switchPiece(blackPlus, blackTime);
        }
    }

    public static void attack(Board board, int originSqrNumber, int targetSqrNumber) {
        Piece attacker = board.getBoardMap().get(originSqrNumber).getPiece();
        Piece victim = board.getBoardMap().get(targetSqrNumber).getPiece();
        board.removePiece(targetSqrNumber);
        movePiece(board, originSqrNumber, targetSqrNumber);
        PieceController.capturePiece(attacker, victim);
    }
}
