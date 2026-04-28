import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        String[] firstLine = reader.readLine().split(" ");
        int N = Integer.parseInt(firstLine[0]);
        int K = Integer.parseInt(firstLine[1]);

        String[] secondLine = reader.readLine().split(" ");
        long[] a = new long[N];
        for (int i = 0; i < N; i++) {
            a[i] = Long.parseLong(secondLine[i]);
        }

        long ans = 0;
        long pref = 0;
        long[] minPref = new long[K];
        for (int i = 0; i < K; i++) {
            minPref[i] = Long.MAX_VALUE;
        }
        minPref[0] = 0;

        int firstRem = 0;
        long firstVal = 0;
        int secondRem = -1;
        long secondVal = Long.MAX_VALUE;

        for (int i = 0; i < N; i++) {
            pref += a[i];
            int curRem = (int)((pref % K + K) % K);

            long cand = Long.MIN_VALUE;
            if (firstRem != curRem) {
                cand = pref - firstVal;
            } else if (secondVal != Long.MAX_VALUE) {
                cand = pref - secondVal;
            }
            if (cand > ans) {
                ans = cand;
            }

            if (pref < minPref[curRem]) {
                minPref[curRem] = pref;

                if (curRem == firstRem) {
                    if (pref < firstVal) {
                        firstVal = pref;
                    }
                } else {
                    if (pref < firstVal) {
                        secondRem = firstRem;
                        secondVal = firstVal;
                        firstRem = curRem;
                        firstVal = pref;
                    } else if (pref < secondVal) {
                        secondRem = curRem;
                        secondVal = pref;
                    }
                }
            }
        }

        writer.write(String.valueOf(ans));

        reader.close();
        writer.close();
    }
}