import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

/**
 * Optimized solution for "Domino Placement".
 * Reads grid row by row, storing only two rows at a time.
 * Time: O(n*m), Memory: O(m)
 */
public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        String[] nm = reader.readLine().split(" ");
        int n = Integer.parseInt(nm[0]);
        int m = Integer.parseInt(nm[1]);

        // Read first row
        char[] prev = reader.readLine().toCharArray();
        int count = 0;

        // Count horizontal dominoes in the first row
        for (int j = 0; j < m - 1; j++) {
            if (prev[j] == '.' && prev[j + 1] == '.') {
                count++;
            }
        }

        // Process remaining rows
        for (int i = 1; i < n; i++) {
            char[] cur = reader.readLine().toCharArray();

            // Count vertical dominoes between prev and cur
            for (int j = 0; j < m; j++) {
                if (prev[j] == '.' && cur[j] == '.') {
                    count++;
                }
            }

            // Count horizontal dominoes in the current row
            for (int j = 0; j < m - 1; j++) {
                if (cur[j] == '.' && cur[j + 1] == '.') {
                    count++;
                }
            }

            // Move to next row
            prev = cur;
        }

        writer.write(String.valueOf(count));
        writer.newLine();

        reader.close();
        writer.close();
    }
}