import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        String program = reader.readLine();
        Set<String> visited = new HashSet<>();
        Set<String> duplicates = new HashSet<>();

        int x = 0, y = 0;
        visited.add(x + "," + y);

        for (char cmd : program.toCharArray()) {
            switch (cmd) {
                case 'U': y++; break;
                case 'D': y--; break;
                case 'R': x++; break;
                case 'L': x--; break;
            }
            String pos = x + "," + y;
            if (visited.contains(pos)) {
                duplicates.add(pos);
            } else {
                visited.add(pos);
            }
        }

        writer.write(String.valueOf(duplicates.size()));

        reader.close();
        writer.close();
    }
}