import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        String s = reader.readLine();
        int n = s.length();
        if (n == 0) {
            writer.write("YES");
            reader.close();
            writer.close();
            return;
        }

        String doubled = s + s;
        boolean found = false;

        for (int i = 0; i < n; i++) {
            String candidate = doubled.substring(i, i + n);
            if (isValid(candidate)) {
                found = true;
                break;
            }
        }

        writer.write(found ? "YES" : "NO");

        reader.close();
        writer.close();
    }

    private static boolean isValid(String t) {
        ArrayDeque<Character> stack = new ArrayDeque<>();
        for (char c : t.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if (c == ')' && top != '(') return false;
                if (c == ']' && top != '[') return false;
                if (c == '}' && top != '{') return false;
            }
        }
        return stack.isEmpty();
    }
}