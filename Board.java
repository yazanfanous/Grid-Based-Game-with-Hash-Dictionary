// Yazan Fanous
// Assignment 2
// October 13, 2025
// Handles the board state, game logic, and layout storage

public class Board implements BoardADT {

    private char[][] theBoard;
    private int board_size;
    private int empty_positions;
    private int max_levels;

    // Constructor to create a new game board
    public Board(int board_size, int empty_positions, int max_levels){
        this.board_size = board_size;
        this.empty_positions = empty_positions;
        this.max_levels = max_levels;

        theBoard = new char[board_size][board_size];
        for (int row = 0; row < board_size; row++){
            for (int col = 0; col < board_size; col++){
                theBoard[row][col] = 'E';
            }
        }
    }

    // Creates and returns a new hash dictionary
    public HashDictionary makeDictionary(){
        return new HashDictionary(9973);
    }

    // Saves a tile symbol at the given row and column
    public void saveTile(int i, int j, char symbol){
        theBoard[i][j] = symbol;
    }

    // Checks if the game is a draw
    public boolean isDraw(char player, int minEmpty){
        if (winner('R') || winner('B')){
            return false;
        }

        int emptyCount = 0;
        for (int row = 0; row < board_size; row++){
            for (int col = 0; col < board_size; col++){
                if (theBoard[row][col] == 'E'){
                    emptyCount++;
                }
            }
        }

        if (minEmpty == 0){
            return emptyCount == 0;
        } 
        else {
            if (emptyCount != minEmpty){
                return false;
            }

            for (int row = 0; row < board_size; row++){
                for (int col = 0; col < board_size; col++){
                    if (theBoard[row][col] == 'E'){
                        boolean adjacentHasPlayer = false;
                        for (int rowOffset = -1; rowOffset <= 1 && !adjacentHasPlayer; rowOffset++){
                            for (int colOffset = -1; colOffset <= 1 && !adjacentHasPlayer; colOffset++){
                                if (rowOffset == 0 && colOffset == 0){
                                    continue;
                                }
                                int neighborRow = row + rowOffset;
                                int neighborCol = col + colOffset;
                                if (neighborRow >= 0 && neighborRow < board_size && neighborCol >= 0 && neighborCol < board_size){
                                    if (theBoard[neighborRow][neighborCol] == player){
                                        adjacentHasPlayer = true;
                                    }
                                }
                            }
                        }
                        if (adjacentHasPlayer){
                            return false;
                        }
                    }
                }
            }
            return true;
        }
    }

    // Checks if the given player has won
    public boolean winner(char player){
        for (int row = 0; row < board_size; row++){
            boolean allMatch = true;
            for (int col = 0; col < board_size; col++){
                if (theBoard[row][col] != player){
                    allMatch = false;
                    break;
                }
            }
            if (allMatch){
                return true;
            }
        }

        for (int col = 0; col < board_size; col++){
            boolean allMatch = true;
            for (int row = 0; row < board_size; row++){
                if (theBoard[row][col] != player){
                    allMatch = false;
                    break;
                }
            }
            if (allMatch){
                return true;
            }
        }

        boolean allMainDiagonal = true;
        for (int i = 0; i < board_size; i++){
            if (theBoard[i][i] != player){
                allMainDiagonal = false;
                break;
            }
        }
        if (allMainDiagonal){
            return true;
        }

        boolean allAntiDiagonal = true;
        for (int i = 0; i < board_size; i++){
            if (theBoard[i][board_size - 1 - i] != player){
                allAntiDiagonal = false;
                break;
            }
        }
        return allAntiDiagonal;
    }

    // Evaluates the board state (win, draw, or ongoing)
    public int evaluate(char player, int minEmpty){
        if (winner('R')){
            return 3;
        } 
        else if (winner('B')){
            return 0;
        } 
        else if (isDraw(player, minEmpty)){
            return 2;
        } 
        else {
            return 1;
        }
    }

    // Checks if this layout already exists in the dictionary
    public int repeatedLayout(HashDictionary table){
        String layout = "";
        for (int row = 0; row < board_size; row++){
            for (int col = 0; col < board_size; col++){
                layout = layout + theBoard[row][col];
            }
        }
        return table.get(layout);
    }

    // Stores the current layout and its score in the dictionary
    public void storeLayout(HashDictionary table, int score){
        String layout = "";
        for (int row = 0; row < board_size; row++){
            for (int col = 0; col < board_size; col++){
                layout = layout + theBoard[row][col];
            }
        }
        Layout data = new Layout(layout, score);
        try {
            table.put(data);
        } 
        catch (DictionaryException e){
        }
    }

    // Checks if a position is empty
    public boolean positionIsEmpty(int row, int column){
        return theBoard[row][column] == 'E';
    }

    // Checks if a position has a computer tile
    public boolean isComputerTile(int row, int column){
        return theBoard[row][column] == 'R';
    }

    // Checks if a position has a human tile
    public boolean isHumanTile(int row, int column){
        return theBoard[row][column] == 'B';
    }
}
