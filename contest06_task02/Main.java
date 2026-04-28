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
        String[] parts = reader.readLine().split(" ");
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = Integer.parseInt(parts[i]);
        }

        boolean[] forbidden = new boolean[n];
        for (int i = 0; i < n; i++) {
            int d = (i + 1 - a[i]) % n;
            if (d < 0) d += n;
            forbidden[d] = true;
        }

        int ans = -1;
        for (int k = 0; k < n; k++) {
            if (!forbidden[k]) {
                ans = k;
                break;
            }
        }

        writer.write(String.valueOf(ans));

        reader.close();
        writer.close();
    }
}