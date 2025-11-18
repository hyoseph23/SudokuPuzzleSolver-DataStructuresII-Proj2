/**
 * A class that represents a move in a Sudoku puzzle using row, column, and number.
 * 
 * @author Hewan Yoseph
 */
public class SudokuMove {
    private final int row; 
    private final int col; 
    private final int num; 

    /**
     * Constructs a SudokuMove with a specific row, column, and number.
     *
     * @param row the row index of the move.
     * @param col the column index of the move.
     * @param num the number placed in the Sudoku cell.
     */
    public SudokuMove(int row, int col, int num) {
        this.row = row; 
        this.col = col; 
        this.num = num; 
    }

    /**
     * Gets the row index of the move.
     *
     * @return the row index.
     */
    public int getRow() {
        return row; 
    }

    /**
     * Gets the column index of the move.
     *
     * @return the column index.
     */
    public int getCol() { 
        return col; 
    }

    /**
     * Gets the number placed in the Sudoku square.
     *
     * @return the number placed.
     */
    public int getNum() { 
        return num; 
    }
}


