import java.util.Stack; 

/**
 * A class that solves a given Sudoku puzzle using multiple helper methods and a backtracking function.
 * 
 * @author Hewan Yoseph
 */
public class SudokuSolver {
    private SudokuPuzzle puzzle; 
    private Stack<SudokuMove> moves = new Stack<SudokuMove>(); 
    private static final int DIGITS = 9;
    private static final int BOX_LENGTH = 3; 

    /**
     * Constructs a SudokuSolver with a given puzzle.
     *
     * @param puzzle the Sudoku puzzle to be solved.
     */
    public SudokuSolver(SudokuPuzzle puzzle) {
        this.puzzle = puzzle; 
    }

    /**
     * Finds the next empty cell in the Sudoku grid.
     *
     * @return an array containing row and column indices of the empty cell. 
     * Null if no empty cells remain.
     */
    private int[] findNextEmptyCell() {
        for (int i = 0;  i < DIGITS; i++) {
            for (int j = 0; j < DIGITS; j++) {
                if (puzzle.nums[i][j] == 0) {
                    return new int[]{i, j};
                }
            }
        }
        return null; 
    }

    /**
     * Checks if the placing a number in a given row and column is valid.
     *
     * @param row the row index.
     * @param col the column index.
     * @param num the number to be placed.
     * @return true if the number placement is valid in row and column, false otherwise.
     */
    private boolean isValidRowCol(int row, int col, int num) {
        for (int i = 0; i < DIGITS; i++) {
            if (puzzle.nums[row][i] == num) {
                return false; 
            }
            if (puzzle.nums[i][col] == num) { 
                return false; 
            }
        }
        return true; 
    }

    /**
     * Checks if the placing a number in a given 3x3 box is valid.
     *
     * @param row the row index.
     * @param col the column index.
     * @param num the number to be placed.
     * @return true if the number placement is valid in the 3x3 box, false otherwise.
     */
    private boolean isValidBox(int row, int col, int num) {
        int boxRow = (row/BOX_LENGTH) * BOX_LENGTH; 
        int boxCol = (col/BOX_LENGTH) * BOX_LENGTH;

        for (int i=0; i < BOX_LENGTH; i++) {
            for (int j=0; j < BOX_LENGTH; j++) { 
                if (puzzle.nums[boxRow + i][boxCol + j] == num) {
                    return false; 
                } 
            }
        }
        return true; 
    }

    /**
     * A backtracking function that solves the Sudoku puzzle.
     *
     * @return true if the puzzle is solved, false if backtracking is required.
     */
    private boolean solvingAide() { 
        int [] nextEmpty = findNextEmptyCell(); 

        // Puzzle is solved if there are no empty cells
        if (nextEmpty == null) {
            return true; 
        }

        int row = nextEmpty[0]; 
        int col = nextEmpty[1]; 

        for (int num=1; num <= DIGITS; num++) {
            if (isValidRowCol(row, col, num) && isValidBox(row, col, num)) {
                puzzle.nums[row][col] = num; 
                SudokuMove move = new SudokuMove(row, col, num); 
                moves.push(move); 

                if (solvingAide()) {
                    return true; 
                }

                // Backtrack if solvingAide fails - undo steps
                puzzle.nums[row][col] = 0; 
                moves.pop(); 
            }
        }
        return false; 
    }

    /**
     * Starts the solving process for the Sudoku puzzle.
     *
     * @return true if the puzzle is solvable, false otherwise.
     */
    public boolean solve() { 
        return solvingAide(); 
    }
}
