import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

/**
 * Solution for "Sheets packaging" problem.
 *
 * Problem: Given a sheet of size n x m and a package of size h x w.
 * You can fold the sheet in half horizontally or vertically any number of times.
 * Folding reduces the size in that direction to ceil(original / 2^k) after k folds.
 * You can also rotate the sheet by 90 degrees.
 * Find the minimum total number of folds needed so that the folded sheet fits into the package.
 *
 * Constraints: 1 ≤ n,m,h,w ≤ 10^18.
 *
 * Approach: Brute force over number of folds in each direction (up to 60, because 2^60 > 10^18).
 * For each pair (folds_n, folds_m) compute new sizes and check if they fit (with or without rotation).
 * Keep the minimum total folds.
 *
 * Time complexity: O(60²) = O(1), memory: O(1).
 */

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        // Read input
        String[] parts = reader.readLine().split(" ");
        long n = Long.parseLong(parts[0]);
        long m = Long.parseLong(parts[1]);
        long h = Long.parseLong(parts[2]);
        long w = Long.parseLong(parts[3]);

        // Precompute powers of two up to 2^60 (since 2^60 > 10^18)
        int maxFolds = 60;
        long[] pow2 = new long[maxFolds + 1];
        pow2[0] = 1;
        for (int i = 1; i <= maxFolds; i++) {
            pow2[i] = pow2[i - 1] * 2;
        }

        long ans = Long.MAX_VALUE;

        // Case 1: no rotation – try to fit (n folded, m folded) into (h, w)
        for (int x = 0; x <= maxFolds; x++) {
            long nx = (n + pow2[x] - 1) / pow2[x]; // ceil(n / 2^x)
            if (nx <= h) {
                // For this x, find minimal y such that folded m fits into w
                for (int y = 0; y <= maxFolds; y++) {
                    long my = (m + pow2[y] - 1) / pow2[y]; // ceil(m / 2^y)
                    if (my <= w) {
                        if (x + y < ans) ans = x + y;
                        break; // since y increases, first valid y gives minimal sum for this x
                    }
                }
            }
        }

        // Case 2: with rotation – try to fit (n folded, m folded) into (w, h)
        for (int x = 0; x <= maxFolds; x++) {
            long nx = (n + pow2[x] - 1) / pow2[x];
            if (nx <= w) {
                for (int y = 0; y <= maxFolds; y++) {
                    long my = (m + pow2[y] - 1) / pow2[y];
                    if (my <= h) {
                        if (x + y < ans) ans = x + y;
                        break;
                    }
                }
            }
        }

        writer.write(String.valueOf(ans));

        reader.close();
        writer.close();
    }
}