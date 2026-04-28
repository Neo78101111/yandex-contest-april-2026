import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        int cases = Integer.parseInt(reader.readLine());
        for (int t = 0; t < cases; t++) {
            String[] first = reader.readLine().split(" ");
            int n = Integer.parseInt(first[0]);
            long d = Long.parseLong(first[1]);

            long sumK = 0;
            int bad = 0;
            for (int i = 1; i <= n; i++) {
                String[] line = reader.readLine().split(" ");
                long ti = Long.parseLong(line[0]);
                long ki = Long.parseLong(line[1]);
                if (ti - sumK < d) {
                    bad = i;
                }
                sumK += ki;
            }
            writer.write(String.valueOf(bad + 1));
            writer.newLine();
        }

        reader.close();
        writer.close();
    }
}