// Yazan Fanous
// Assignment 2
// October 13, 2025
// Stores a board layout string and its corresponding score

public class Layout {

    private String boardLayout;
    private int score;

    // Creates a layout with a board configuration and score
    public Layout(String boardLayout, int score){
        this.boardLayout = boardLayout;
        this.score = score;
    }

    // Returns the board layout string
    public String getBoardLayout(){
        return boardLayout;
    }

    // Returns the score associated with this layout
    public int getScore(){
        return score;
    }
}
