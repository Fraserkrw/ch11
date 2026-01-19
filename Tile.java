public class Tile {
   
    private int value = 0;
    private char letter = 'a';
    
    public Tile(char letter, int value) {
        this.letter = letter;
        this.value = value;
    }
    
    public static void printTile (Tile a) {
        System.out.println(a);
    }
    
    public String toString() {
        return "Tile " + letter + " Worth " + value + " pts.";
    }
    
    public boolean equals (Tile t) {
        return this.letter == t.letter;
    }
    
    public void setValue(int value) {
        this.value = value;
    }
    
    public int getValue() {
        return this.value;
    }
    
    public void setLetter(char letter) {
        this.letter = letter;
    }
    
    public char getLetter() {
        return this.letter;
    }
}