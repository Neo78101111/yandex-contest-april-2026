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
        String[] words = new String[n];
        for (int i = 0; i < n; i++) {
            words[i] = reader.readLine();
        }
        int L = words[0].length();

        int left = 0, right = L;
        while (left < right) {
            int mid = (left + right + 1) / 2;
            if (check(words, mid)) {
                left = mid;
            } else {
                right = mid - 1;
            }
        }
        writer.write(String.valueOf(left));
        writer.newLine();

        reader.close();
        writer.close();
    }

    private static boolean check(String[] words, int k) {
        Map<String, Integer> count = new HashMap<>();
        for (String s : words) {
            String prefix = s.substring(0, k);
            count.put(prefix, count.getOrDefault(prefix, 0) + 1);
        }
        for (int c : count.values()) {
            if (c % 2 != 0) {
                return false;
            }
        }
        return true;
    }
}