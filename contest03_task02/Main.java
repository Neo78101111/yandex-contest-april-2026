import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

/**
 * Solution for "Exam in the Bunker" problem.
 *
 * Problem: Place n students into rows satisfying:
 *   1) Row sizes differ by at most 1.
 *   2) If sizes differ, adjacent rows must have different sizes (alternating).
 *   3) Minimize |rows| - |max students in a row|.
 *
 * Approach: Brute force over possible number of rows r up to ~2e6.
 * For each r, check three cases:
 *   - All rows equal (n % r == 0).
 *   - Alternating patterns with ceil(r/2) larger rows and floor(r/2) smaller rows,
 *     or the opposite.
 * Compute candidate m = max students per row and take min |r - m|.
 *
 * Complexity: O(min(2e6, n)) time, O(1) memory.
 * Works for n up to 1e12 within 2 seconds.
 */

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        long n = Long.parseLong(reader.readLine());
        long ans = Long.MAX_VALUE;
        // Upper bound for rows: sqrt(n) is ~1e6, but we use 2e6 for safety.
        long limit = Math.min(2_000_000L, n);

        for (long r = 1; r <= limit; r++) {
            // Case 1: all rows have same size m = n / r
            if (n % r == 0) {
                long m = n / r;
                long diff = Math.abs(r - m);
                if (diff < ans) ans = diff;
            }

            // For alternating patterns we need two possibilities:
            // a = ceil(r/2), b = floor(r/2) OR a = floor(r/2), b = ceil(r/2)
            long a1 = (r + 1) / 2; // ceil
            long a2 = r / 2; // floor

            // Pattern 1: a1 rows with m, a2 rows with m-1
            // Then n = a1*m + a2*(m-1) = r*m - a2 -> m = (n + a2)/r
            // Equivalent condition: (n - a1) % r == 0
            long rest1 = n - a1;
            if (rest1 > 0 && rest1 % r == 0) {
                long m = rest1 / r + 1; // because m = (n - a1)/r + 1 = (n + a2)/r
                long diff = Math.abs(r - m);
                if (diff < ans) ans = diff;
            }

            // Pattern 2: a2 rows with m, a1 rows with m-1
            // Then n = a2*m + a1*(m-1) = r*m - a1 -> m = (n + a1)/r
            // Condition: (n - a2) % r == 0
            long rest2 = n - a2;
            if (rest2 > 0 && rest2 % r == 0) {
                long m = rest2 / r + 1;
                long diff = Math.abs(r - m);
                if (diff < ans) ans = diff;
            }
        }

        writer.write(String.valueOf(ans));

        reader.close();
        writer.close();
    }
}