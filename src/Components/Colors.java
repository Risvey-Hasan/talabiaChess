package Components;

import java.io.Serializable;

public enum Colors implements Serializable {
    COLOR1("WHITE"),
    COLOR2("BLACK");
    final String color;

    Colors(String color) {
        this.color = color;
    }

    public String toString() {
        return this.color;
    }
}
