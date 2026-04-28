import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        String[] parts = reader.readLine().trim().split(" ");
        int n = Integer.parseInt(parts[0]);
        List<Integer> balls = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            balls.add(Integer.parseInt(parts[i]));
        }

        int totalRemoved = 0;
        boolean changed;

        do {
            changed = false;
            int i = 0;
            while (i < balls.size()) {
                int color = balls.get(i);
                int j = i;
                while (j < balls.size() && balls.get(j) == color) {
                    j++;
                }
                int len = j - i;
                if (len >= 3) {
                    for (int k = 0; k < len; k++) {
                        balls.remove(i);
                    }
                    totalRemoved += len;
                    changed = true;
                    break;
                } else {
                    i = j;
                }
            }
        } while (changed);

        writer.write(String.valueOf(totalRemoved));

        reader.close();
        writer.close();
    }
}