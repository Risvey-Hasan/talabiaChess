package Components;
public enum BoardDimension {
    WIDTH(7),
    HEIGHT(6);
    final int value;
    BoardDimension(int value){
        this.value = value;
    }

    public int getValue(){
        return this.value;
    }
}

