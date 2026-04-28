import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        String s = reader.readLine();
        int[] count = new int[10];
        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            int d = s.charAt(i) - '0';
            count[d]++;
            sum += d;
        }
        int r = sum % 3;
        if (r != 0) {
            if (r == 1) {
                boolean removed = false;
                for (int d : new int[]{1, 4, 7}) {
                    if (count[d] > 0) {
                        count[d]--;
                        removed = true;
                        break;
                    }
                }
                if (!removed) {
                    int[] cand = {2, 5, 8};
                    int toRemove = 2;
                    for (int d : cand) {
                        if (count[d] >= toRemove) {
                            count[d] -= toRemove;
                            break;
                        } else if (count[d] > 0) {
                            toRemove -= count[d];
                            count[d] = 0;
                        }
                    }
                }
            } else {
                boolean removed = false;
                for (int d : new int[]{2, 5, 8}) {
                    if (count[d] > 0) {
                        count[d]--;
                        removed = true;
                        break;
                    }
                }
                if (!removed) {
                    int[] cand = {1, 4, 7};
                    int toRemove = 2;
                    for (int d : cand) {
                        if (count[d] >= toRemove) {
                            count[d] -= toRemove;
                            break;
                        } else if (count[d] > 0) {
                            toRemove -= count[d];
                            count[d] = 0;
                        }
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 9; i >= 0; i--) {
            for (int j = 0; j < count[i]; j++) {
                sb.append((char) ('0' + i));
            }
        }
        writer.write(sb.toString());

        reader.close();
        writer.close();
    }
}