import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

/**
 * Solution for "Rebus" problem.
 *
 * Problem: The input string contains words (pictures) surrounded by apostrophes.
 * For each part (separated by spaces), apostrophes on the left (i) and right (j)
 * mean we must remove i first letters and j last letters from the word.
 * Then concatenate all remaining pieces.
 *
 * Constraints: Input length ≤ 100, input consists of lowercase letters, spaces,
 * and apostrophes (ASCII 39). It's guaranteed that removals are possible.
 *
 * Approach: Split by spaces, for each part count left/right apostrophes,
 * extract the word, remove required letters, and append.
 *
 * Time complexity: O(L), memory: O(L) where L ≤ 100.
 */

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        String s = reader.readLine();
        if (s != null) {
            // Split by spaces – each part is one picture with its apostrophes
            String[] parts = s.split(" ");
            StringBuilder result = new StringBuilder();

            for (String part : parts) {
                if (part.isEmpty()) continue; // skip empty tokens (e.g., multiple spaces)

                // Count apostrophes from the left
                int left = 0;
                while (left < part.length() && part.charAt(left) == '\'') {
                    left++;
                }
                // Find the last non-apostrophe character (last letter of the word)
                int right = part.length() - 1;
                while (right >= 0 && part.charAt(right) == '\'') {
                    right--;
                }

                // If there are no letters (e.g., "''"), skip
                if (left > right) continue;


                // Extract the word (without apostrophes)
                String word = part.substring(left, right + 1);
                int leftApost = left; // number of apostrophes on the left
                int rightApost = part.length() - right - 1; // Number of apostrophes on the right

                int len = word.length();

                // Remove leftApost from start and rightApost from end
                result.append(word.substring(leftApost, len - rightApost));
            }
            writer.write(result.toString());
        }

        reader.close();
        writer.close();
    }
}