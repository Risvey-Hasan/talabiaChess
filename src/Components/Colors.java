package Components;
public enum Colors {
    COLOR1("WHITE"),
    COLOR2("BLACK");
    final String color;

    Colors(String color) {
        this.color = color;
    }
    public String toString(){
        return this.color;
    }
}
