package Components.Board;

import Components.BoardDimension;
import Components.Colors;
import Components.Game.Player;
import Components.Piece.Piece;
import Components.Piece.PieceController;
import Components.Piece.Type.Plus;
import Components.Piece.Type.Sun;
import Components.Piece.Type.Time;
import Components.base.Model;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


/**
 * @author KAWSAR
 */
public class BoardModel extends Model {
    static Square selectedSquare = null;
    protected final int WIDTH = BoardDimension.WIDTH.getValue();
    protected final int HEIGHT = BoardDimension.HEIGHT.getValue();
    private final Map<Integer, Square> boardMap = new HashMap<>();
    public ArrayList<Square> movableSqrs = new ArrayList<>();
    public ArrayList<Square> underAttackSqrs = new ArrayList<>();
    protected int totalSquares;
    Player player1 = null;
    Player player2 = null;
    private ArrayList<Piece> whitePluses = new ArrayList<>();
    private ArrayList<Piece> whiteTimes = new ArrayList<>();
    private ArrayList<Piece> blackPluses = new ArrayList<>();
    private ArrayList<Piece> blackTimes = new ArrayList<>();
    private int moveCount = 0;

    protected BoardModel() {
        for (int i = 0; i < WIDTH * HEIGHT; i++) {
            this.boardMap.put(i, new Square(i));
        }
        totalSquares = (WIDTH * HEIGHT) - 1;
    }

    protected void setPlayers(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
    }

    protected void selectPiece(int squareNumber) {
        //Select the corresponding square for the requested piece
        Square square = this.getSquare(squareNumber);
        if (square.getPiece() != null) {
            selectedSquare = square;
            movableSqrs.add(square);
            selectedSquare.select();
            this.defineTrajectory(square);
        }
    }


    /**
     * @author KAWSAR
     */
    protected void placePiece(Piece piece, int targetSquare) {
        this.boardMap.get(targetSquare).setPiece(piece);
        PieceController.move(piece, targetSquare);

        if(whiteTimes.size() < 2 || whitePluses.size() < 2 || blackTimes.size() < 2 || blackPluses.size() < 2){
            if(piece instanceof Plus && piece.getColor().equals(Colors.WHITE)){
                whitePluses.add(piece);
            }
            if(piece instanceof Time && piece.getColor().equals(Colors.WHITE)){
                whiteTimes.add(piece);
            }
            if(piece instanceof Plus && piece.getColor().equals(Colors.BLACK)){
                blackPluses.add(piece);
            }
            if(piece instanceof Time && piece.getColor().equals(Colors.BLACK)){
                blackTimes.add(piece);
            }
        }
    }

    protected void placePiece(Piece piece) {
        this.boardMap.get(piece.getPosSquare()).setPiece(piece);
        PieceController.move(piece, piece.getPosSquare());

        if(whiteTimes.size() < 2 || whitePluses.size() < 2 || blackTimes.size() < 2 || blackPluses.size() < 2){
            if(piece instanceof Plus && piece.getColor().equals(Colors.WHITE)){
                whitePluses.add(piece);
            }
            if(piece instanceof Time && piece.getColor().equals(Colors.WHITE)){
                whiteTimes.add(piece);
            }
            if(piece instanceof Plus && piece.getColor().equals(Colors.BLACK)){
                blackPluses.add(piece);
            }
            if(piece instanceof Time && piece.getColor().equals(Colors.BLACK)){
                blackTimes.add(piece);
            }
        }
    }

    protected void movePiece(int targetSqrNumber) {
        Square originSqr = selectedSquare;
        Square targetSqr = boardMap.get(targetSqrNumber);
        Piece targetPiece = targetSqr.getPiece();

//        Attack or move
        if (targetPiece != null && targetPiece.isUnderAttack() && targetSqr.getMovable()) {
            PieceController.capturePiece(originSqr.getPiece(), targetSqr.getPiece());
            removePiece(targetSqrNumber);
            placePiece(originSqr.getPiece(), targetSqrNumber);
            removePiece(selectedSquare.number);
            if(targetPiece instanceof Sun){
                if (targetPiece.getColor().equals(player1.getColor())){
                    player2.setWinner();
                }
                else{
                    player1.setWinner();
                }
            }
        } else if (targetSqr.getMovable() && targetPiece == null) {
            PieceController.move(originSqr.getPiece(), targetSqrNumber);
            placePiece(originSqr.getPiece(), targetSqrNumber);
            removePiece(selectedSquare.number);
        }

        this.clearMovables();
        this.clearSelectedSquare();

        //Change turn after move
        if(player2.turn){
            player2.turn = false;
            player1.turn = true;
        }else{
            player2.turn = true;
            player1.turn = false;
        }

        if(this.moveCount < 3){
            this.moveCount += 1;
        }else{
            this.twistPieces();
            this.moveCount = 0;
        }
    }

    protected Square getSquare(int sqrNumber) {
        return this.boardMap.get(sqrNumber);
    }

    protected Map<Integer, Square> getBoardMap() {
        return this.boardMap;
    }

    protected void removePiece(int squareNumber) {
        this.boardMap.get(squareNumber).removePiece();
    }

    /**
     * @author KAWSAR
     */
    public void addLegalMoves(Square square) {
        movableSqrs.add(square);
        if(square.getUnderAttack()){
            this.underAttackSqrs.add(square);
        }
    }

    protected void clearSelectedSquare() {
        if (selectedSquare != null) {
            selectedSquare.deselect();
        }
    }

    protected void clearMovables() {
        if (movableSqrs.size() > 0) {
            for (Square square : movableSqrs) {
                boardMap.get(square.number).deselect();
            }
            movableSqrs.clear();
        }
        if(underAttackSqrs.size()>0){
            for (Square square : underAttackSqrs) {
                boardMap.get(square.number).setUnderAttack(false);
                boardMap.get(square.number).getPiece().setUnderAttack(false);
            }
            underAttackSqrs.clear();
        }
    }

    protected void defineTrajectory(Square square) {
        PieceController.highlightTrajectory(this.boardMap, square.getPiece());
    }

    protected void twistPieces() {
        Piece whitePlus = null;
        Piece whiteTime = null;
        int whitePlusPos;
        int whiteTimePos;

        Piece blackPlus = null;
        Piece blackTime = null;
        int blackPlusPos;
        int blackTimePos;

        for(int i = 0; i < 2; i++){
            if(whitePlus == null)
                whitePlus = (!whitePluses.get(i).getIsCaptured()) ? whitePluses.get(i) : null;
            if(whiteTime == null)
                whiteTime = (!whiteTimes.get(i).getIsCaptured()) ? whiteTimes.get(i) : null;
            if(whitePlus != null && whiteTime != null){
                whitePlusPos = whitePlus.getPosSquare();
                whiteTimePos = whiteTime.getPosSquare();
                placePiece(whitePlus, whiteTimePos);
                placePiece(whiteTime, whitePlusPos);
                whitePlus = null;
                whiteTime = null;
            }

            if(blackPlus == null)
                blackPlus = (!blackPluses.get(i).getIsCaptured()) ? blackPluses.get(i) : null;
            if(blackTime == null)
                blackTime = (!blackTimes.get(i).getIsCaptured()) ? blackTimes.get(i) : null;
            if(blackPlus != null && blackTime != null){
                blackPlusPos = blackPlus.getPosSquare();
                blackTimePos = blackTime.getPosSquare();
                placePiece(blackPlus, blackTimePos);
                placePiece(blackTime, blackPlusPos);
                blackPlus = null;
                blackTime = null;
            }
        }
    }

    public String toString() {
        return this.boardMap.toString();
    }
}
