import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        int n = Integer.parseInt(reader.readLine());
        for (int i = 0; i < n; i++) {
            reader.readLine();
        }

        int m = Integer.parseInt(reader.readLine());
        Map<String, Integer> scores = new HashMap<>();
        int curA = 0, curB = 0;

        for (int i = 0; i < m; i++) {
            String line = reader.readLine();
            String[] parts = line.split(" ");
            String[] ab = parts[0].split(":");
            int a = Integer.parseInt(ab[0]);
            int b = Integer.parseInt(ab[1]);
            String name = parts[1];

            int add = (a - curA) + (b - curB);
            scores.put(name, scores.getOrDefault(name, 0) + add);

            curA = a;
            curB = b;
        }

        String bestName = "";
        int bestScore = -1;
        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            if (entry.getValue() > bestScore) {
                bestScore = entry.getValue();
                bestName = entry.getKey();
            }
        }

        writer.write(bestName + " " + bestScore);

        reader.close();
        writer.close();
    }
}