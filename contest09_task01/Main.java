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
        int n = s.length();
        int sum = 0;
        int minVal = 27;
        for (int i = 0; i < n; i++) {
            int val = 26 - (s.charAt(i) - 'A');
            sum += val;
            if (val < minVal) minVal = val;
        }
        double avg = (double) sum / n;
        int rounded = (int) Math.floor(avg + 0.5);
        if (rounded > minVal + 1) rounded = minVal + 1;
        char result = (char) ('A' + (26 - rounded));
        writer.write(result);

        reader.close();
        writer.close();
    }
}