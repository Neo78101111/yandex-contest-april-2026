import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        String[] first = reader.readLine().split(" ");
        int n = Integer.parseInt(first[0]);
        int m = Integer.parseInt(first[1]);
        int k = Integer.parseInt(first[2]);

        StringBuilder[] windows = new StringBuilder[n];
        for (int i = 0; i < n; i++) {
            windows[i] = new StringBuilder();
        }
        int cur = 0;
        String clipboard = "";

        for (int i = 0; i < m; i++) {
            String cmd = reader.readLine();
            if (cmd.equals("Next")) {
                cur = (cur + 1) % n;
            } else if (cmd.equals("Backspace")) {
                StringBuilder sb = windows[cur];
                if (sb.length() > 0) {
                    sb.deleteCharAt(sb.length() - 1);
                }
            } else if (cmd.equals("Copy")) {
                StringBuilder sb = windows[cur];
                int len = sb.length();
                int start = Math.max(0, len - k);
                clipboard = sb.substring(start);
            } else if (cmd.equals("Paste")) {
                windows[cur].append(clipboard);
            } else {
                windows[cur].append(cmd);
            }
        }

        StringBuilder current = windows[cur];
        if (current.length() == 0) {
            writer.write("Empty");
        } else {
            int start = Math.max(0, current.length() - k);
            writer.write(current.substring(start));
        }

        reader.close();
        writer.close();
    }
}