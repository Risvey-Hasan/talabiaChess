package Components;

import java.io.Serializable;

/**
 * @author KAWSAR
 * Board dimentions for the model board
 */
public enum BoardDimension implements Serializable {
    WIDTH(7),
    HEIGHT(6);
    final int value;

    BoardDimension(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }
}

