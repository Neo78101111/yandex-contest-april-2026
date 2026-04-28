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
        long left = Long.MIN_VALUE;
        long right = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            String[] parts = reader.readLine().split(" ");
            long x = Long.parseLong(parts[0]);
            long d = Long.parseLong(parts[1]);
            long l = x - d;
            long r = x + d;
            if (l > left) left = l;
            if (r < right) right = r;
        }

        if (left <= right) {
            writer.write(String.valueOf(right));
        } else {
            writer.write("-1");
        }

        reader.close();
        writer.close();
    }
}