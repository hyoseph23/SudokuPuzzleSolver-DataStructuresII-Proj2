import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.*;

/**
 * A class repersenting a Sudoku puzzle with methods to load and compare puzzles.
 * 
 * @author Hewan Yoseph
 */
public class SudokuPuzzle {
    protected int[][] nums;
    private String puzzleFileName;
    private static final int DIGITS = 9;
    private static final Scanner fileScanner = new Scanner((System.in));

    /**
     * Constructs an empty Sudoku puzzle.
     */
    public SudokuPuzzle() {
        nums = new int[DIGITS][DIGITS];
    }

    /**
     * Loads Sudoku puzzle from a given file.
     *
     * @param fileName the name of the file containing the puzzle.
     */
    public void loadPuzzle(String fileName) {
        // Scan the puzzle for numbers in the sudoku cells 
        Scanner intScanner = null;
        try {
            intScanner = new Scanner(new File(fileName));
            for (int i = 0; i < DIGITS; i++) {
                for (int j = 0; j < DIGITS; j++) {
                    if (intScanner.hasNextInt()) {
                        nums[i][j] = intScanner.nextInt();
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    }

    /**
     * Asks the user for a puzzle filename, loads the puzzle, and loads a solution puzzle if given.
     *
     * @throws IOException if there is an error reading user input.
     */
    public void populatePuzzle() throws IOException {
        System.out.println("Enter the filename of the puzzle: "); 
        String puzzleFileName = fileScanner.nextLine(); 
        
        this.loadPuzzle(puzzleFileName);
        
        System.out.println("Sudoku Puzzle Loaded:");
        System.out.println(this.toString()); 

        System.out.println("Enter filename of solution puzzle (press Enter to skip): "); 
        
        SudokuPuzzle solutionPuzzle = new SudokuPuzzle(); 
        solutionPuzzle.puzzleFileName = fileScanner.nextLine(); 

        if (!solutionPuzzle.puzzleFileName.isEmpty()) {
            solutionPuzzle.loadPuzzle(solutionPuzzle.puzzleFileName);
            System.out.println("Solution puzzle loaded successfully.");
            System.out.println(solutionPuzzle.toString()); 
        } else {
            System.out.println("No solution file provided.");
        }
    }

    /**
     * Checks if this Sudoku puzzle is equal to another puzzle.
     *
     * @param otherPuzzle the Sudoku puzzle to compare with.
     * @return true if the puzzles are equal, false otherwise.
     */
    public boolean equals(SudokuPuzzle otherPuzzle) {
        // Check if the two puzzles are equal 
        if (this == otherPuzzle) {
            return true;
        }

        // Check if otherPuzzle is valid
        if (otherPuzzle == null) {
            return false;
        }
        // Compare the two puzzles square by square 
        for (int i = 0; i < DIGITS; i++) {
            for (int j = 0; j < DIGITS; j++) {
                if (this.nums[i][j] != otherPuzzle.nums[i][j]) {
                    return false; 
                }
            }
        }
        return true; 
    }

    /**
     * Returns a string representation of the Sudoku puzzle.
     *
     * @return a formatted string of the Sudoku grid.
     */
    @Override
    public String toString() { 
        String puzzleString = "";
        for (int i=0; i < DIGITS; i++) { 
            int [] row = nums[i]; 
            for (int j=0; j < DIGITS; j++) {
                puzzleString += " " + String.valueOf(row[j]) + " "; 
            }
            puzzleString += "\n"; 
        }
        return puzzleString; 
    } 
}


