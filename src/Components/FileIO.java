package Components;
import Components.Game.Player;
import Components.Piece.Piece;
import java.io.*;
import java.util.ArrayList;


/**
 * @author BIN AFEEF ABDULLAH
 * Save every pieces and players to file and load.
 */

public class FileIO{
    static String piecePath = new File(System.getProperty("user.dir")).getPath() + "\\assets\\Pieces.dat";
    static String playersPath = new File(System.getProperty("user.dir")).getPath() + "\\assets\\Players.dat";

//    Save Pieces to the file
    private static void savePieces(ArrayList<Piece> pieces) {
        try {
//            Clear the previous filth from the file before saving new game
            FileOutputStream resetFile = new FileOutputStream(piecePath);
            resetFile.getChannel().truncate(0);
            resetFile.close();

//            Save the new pieces
            FileOutputStream fileOut = new FileOutputStream(piecePath, true);
            fileOut.getChannel().truncate(0);
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            for (Piece piece : pieces) {
                out.writeObject(piece);
            }
            fileOut.close();
            out.close();
        } catch (IOException ignored){
        }
    }

//    Load saved pieces from the file
    private static ArrayList<Piece> loadPieces() {
        ArrayList<Piece> pieces = new ArrayList<>();
        try {
            FileInputStream fileIn = new FileInputStream(piecePath);
            ObjectInputStream objectIn = new ObjectInputStream(fileIn);
            while (true){
                try {
                    Piece piece = (Piece) objectIn.readObject();
                    piece.generateView();
                    pieces.add(piece);
                } catch (EOFException | ClassNotFoundException ignored){
                    break;
                }
            }
            fileIn.close();
            objectIn.close();
        }catch (IOException ignored){
            return null;
        }
        return pieces;
    }

//    Save players
    public static void savePlayers(Player player1, Player player2){
        try {
            ArrayList<Piece> allPieces = new ArrayList<>();
            allPieces.addAll(player1.getAllPieces());
            allPieces.addAll(player2.getAllPieces());
            savePieces(allPieces);

//            Clear the previous filth from the file before saving new game
            FileOutputStream resetFile = new FileOutputStream(playersPath);
            resetFile.getChannel().truncate(0);
            resetFile.close();

//            Save the players
            FileOutputStream fileOut = new FileOutputStream(playersPath, true);
            fileOut.getChannel().truncate(0);
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(player1);
            out.writeObject(player2);
            fileOut.close();
            out.close();
        } catch (IOException ignored){
        }
    }

//    Load players
    public static ArrayList<Player> loadPlayers(){
        ArrayList<Player> players = new ArrayList<>();
        try {
            FileInputStream fileIn = new FileInputStream(playersPath);
            ObjectInputStream objectIn = new ObjectInputStream(fileIn);
            while (true){
                try {
                    Player player = (Player) objectIn.readObject();
                    player.initiateLists();
                    players.add(player);
                } catch (EOFException | ClassNotFoundException ignored){
                    break;
                }
            }
            fileIn.close();
            objectIn.close();
        }catch (IOException ignored){
            return null;
        }

//        Distribute all the pieces properly to the players
        Player player0 = players.get(0);
        Player player1 = players.get(1);
        ArrayList<Piece> pieces = loadPieces();


        for(Piece piece: pieces){
            if(piece.getColor().equals(player0.getColor())){
                player0.addPiece(piece);
            }else {
                player1.addPiece(piece);
            }
        }

        return players;

    }
}
