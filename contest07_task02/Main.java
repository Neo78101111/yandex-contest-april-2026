import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        int n = Integer.parseInt(reader.readLine());
        String[] parts = reader.readLine().split(" ");
        int[] p = new int[n];
        for (int i = 0; i < n; i++) {
            p[i] = Integer.parseInt(parts[i]);
        }

        HashMap<Integer, Integer> count = new HashMap<>();
        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < n; right++) {
            count.put(p[right], count.getOrDefault(p[right], 0) + 1);

            while (count.size() > 2) {
                int leftVal = p[left];
                int cnt = count.get(leftVal);
                if (cnt == 1) {
                    count.remove(leftVal);
                } else {
                    count.put(leftVal, cnt - 1);
                }
                left++;
            }

            if (count.size() == 2) {
                maxLen = Math.max(maxLen, right - left + 1);
            }
        }

        writer.write(String.valueOf(maxLen));

        reader.close();
        writer.close();
    }
}