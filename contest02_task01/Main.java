import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

/**
 * Solution for "Ahaha" problem.
 *
 * Problem: Find the longest substring consisting only of alternating 'a' and 'h'.
 * For example, "ahahaha", "hah", "a" are valid; "aa", "hh", "abacaba" are not.
 *
 * Approach: Single pass with state of current alternating sequence.
 * Time complexity: O(n), memory: O(1).
 */

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        int n = Integer.parseInt(reader.readLine());
        String s = reader.readLine();

        int maxLen = 0; // global maximum length found
        int curLen = 0; // current alternating sequence length
        char last = 0; // last character of current sequence

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            // Only 'a' and 'h' can be part of laughter
            if (c == 'a' || c == 'h') {
                if (curLen == 0) {
                    // Start new sequence
                    curLen = 1;
                } else {
                    // Continue only if characters alternate
                    if (c != last) {
                        curLen++;
                    } else {
                        // Same character breaks alternation -> start new sequence of length 1
                        curLen = 1;
                    }
                }
                last = c; // remember last character
                if (curLen > maxLen) {
                    maxLen = curLen;
                }
            } else {
                // Invalid character resets the sequence
                curLen = 0;
                last = 0;
            }
        }

        writer.write(String.valueOf(maxLen));
        writer.newLine();

        reader.close();
        writer.close();
    }
}