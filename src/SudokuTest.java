import java.io.IOException;
import java.util.Scanner;

/**
 * A test class for solving and verifying a Sudoku puzzle.
 * 
* @author Hewan Yoseph
 */
public class SudokuTest {
    private static final Scanner scanner = new Scanner(System.in);

     /**
     * The main method to execute the Sudoku puzzle solver and verifier.
     *
     * @param args command-line arguments (not used).
     */
    public static void main(String[] args) {
        SudokuPuzzle puzzle = new SudokuPuzzle();
        try {
            // Method will use scanner to ask for puzzle file and optional solution
            puzzle.populatePuzzle(); 

            // Solve the puzzle
            SudokuSolver solving = new SudokuSolver(puzzle);
            if (solving.solve()) {
                System.out.println("Here is the solved sudoku puzzle:");
                System.out.println(puzzle);

                // Compare with the provided solution if available
                System.out.println("Enter the solution filename to check correctness (press Enter to if solution isn't provided): ");
                String solutionFile = scanner.nextLine().trim();

                if (!solutionFile.isEmpty()) {
                    SudokuPuzzle solutionPuzzle = new SudokuPuzzle();
                    solutionPuzzle.loadPuzzle(solutionFile);

                    if (puzzle.equals(solutionPuzzle)) {
                        System.out.println("The solved puzzle matches the provided solution puzzle! Yay!");
                    } else {
                        System.out.println("The solved puzzle does not match the provided solution puzzle.");
                    }
                }
            } else {
                System.out.println("This puzzle does not have a solution. ");
            }
        } catch (IOException e) {
            System.out.println("An error was found with the provided file:  " + e.getMessage());
        }
    }
}


