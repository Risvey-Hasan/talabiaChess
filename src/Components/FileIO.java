package Components;
import Components.Piece.Piece;
import Components.Piece.PieceFactory;

import java.io.*;
import java.util.ArrayList;

public class FileIO{
    static String path = new File(System.getProperty("user.dir")).getPath() + "\\assets\\Pieces.dat";
    public static void savePieces(ArrayList<Piece> pieces) {
        try {
//            FileOutputStream resetFile = new FileOutputStream(path);
//            resetFile.getChannel().truncate(0);
//            resetFile.close();
            FileOutputStream fileOut = new FileOutputStream(path, true);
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

    public static ArrayList<Piece> loadPieces() {
        ArrayList<Piece> pieces = new ArrayList<>();
        try {
            FileInputStream fileIn = new FileInputStream(path);
            ObjectInputStream objectIn = new ObjectInputStream(fileIn);
            while (true){
                try {
                    Piece piece = (Piece) objectIn.readObject();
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
}
