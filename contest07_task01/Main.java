import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        int n = Integer.parseInt(reader.readLine());
        String s = reader.readLine();

        int offset = n;
        int[] freq = new int[2 * n + 1];
        int sum = 0;
        freq[offset] = 1;

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == 'a') {
                sum++;
            } else {
                sum--;
            }
            freq[sum + offset]++;
        }

        long ans = 0;
        for (int i = 0; i < freq.length; i++) {
            int cnt = freq[i];
            if (cnt > 1) {
                ans += (long) cnt * (cnt - 1) / 2;
            }
        }

        writer.write(String.valueOf(ans));

        reader.close();
        writer.close();
    }
}