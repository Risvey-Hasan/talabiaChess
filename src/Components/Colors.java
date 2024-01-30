package Components;

import java.io.Serializable;

/**
 * @author KAWSAR
 * Color entity for player and the pieces
 */
public enum Colors implements Serializable {
    WHITE("WHITE"),
    BLACK("BLACK");
    final String color;

    Colors(String color) {
        this.color = color;
    }

    public String toString() {
        return this.color;
    }
}
