import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

/**
 * Solution for "Domino Placement" problem.
 * Counts the number of ways to place a 2x1 domino (or rotated 1x2)
 * on a grid with blocked cells ('#') and free cells ('.').
 *
 * Time complexity: O(n*m)
 * Memory complexity: O(n*m)
 */

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        // Read grid dimensions
        String[] nm = reader.readLine().split(" ");
        int n = Integer.parseInt(nm[0]);
        int m = Integer.parseInt(nm[1]);
        // Read the grid
        char[][] grid = new char[n][];
        for (int i = 0; i < n; i++) {
            grid[i] = reader.readLine().toCharArray();
        }

        int count = 0;
        // Iterate over every cell
        for (int i = 0; i < n; i++) {

            for (int j = 0; j < m; j++) {
                // Horizontal domino: cells (i, j) and (i, j+1)
                // We count it only once when left cell is current
                if (j + 1 < m && grid[i][j] == '.' && grid[i][j + 1] == '.') {
                    count++;
                }
                // Vertical domino: cells (i, j) and (i+1, j)
                // We count it only once when top cell is current
                if (i + 1 < n && grid[i][j] == '.' && grid[i + 1][j] == '.') {
                    count++;
                }
            }
        }

        // Output the result
        writer.write(String.valueOf(count));
        writer.newLine();

        reader.close();
        writer.close();
    }
}