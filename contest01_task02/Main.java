import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

/**
 * Solution for "Standing Wave" problem.
 *
 * Problem: We have a very long string (positions 1..1e9). Initially all heights are 0.
 * There are n quantum events. Each event (l, r, x) changes heights in range [l, r]
 * with alternating signs: +x at l, -x at l+1, +x at l+2, ..., up to r.
 * After all events, answer m queries: height at given positions (queries sorted ascending).
 *
 * Constraints: n, m ≤ 1000, so O(n*m) is acceptable.
 *
 * Time complexity: O(n*m)
 * Memory complexity: O(n)
 */

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        // Read n and m
        String[] firstLine = reader.readLine().split(" ");
        int n = Integer.parseInt(firstLine[0]);
        int m = Integer.parseInt(firstLine[1]);

        // Store all events
        int[] l = new int[n];
        int[] r = new int[n];
        int[] x = new int[n];

        for (int i = 0; i < n; i++) {
            String[] event = reader.readLine().split(" ");
            l[i] = Integer.parseInt(event[0]);
            r[i] = Integer.parseInt(event[1]);
            x[i] = Integer.parseInt(event[2]);
        }

        // Process each query
        for (int i = 0; i < m; i++) {
            int q = Integer.parseInt(reader.readLine());
            int height = 0;

            // Check all events that affect position q
            for (int j = 0; j < n; j++) {
                if (q >= l[j] && q <= r[j]) {
                    // Determine sign: +x if (q - l) is even, -x if odd
                    if (((q - l[j]) & 1) == 0) {
                        height += x[j];
                    } else {
                        height -= x[j];
                    }
                }
            }
            writer.write(String.valueOf(height));
            writer.newLine();
        }

        reader.close();
        writer.close();
    }
}