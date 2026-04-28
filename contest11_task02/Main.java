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

        int n = Integer.parseInt(reader.readLine());
        String correct = reader.readLine();
        int m = Integer.parseInt(reader.readLine());
        String[] answers = new String[m];
        int[] correctCnt = new int[m];
        for (int i = 0; i < m; i++) {
            answers[i] = reader.readLine();
            int cnt = 0;
            for (int k = 0; k < n; k++) {
                if (answers[i].charAt(k) == correct.charAt(k)) cnt++;
            }
            correctCnt[i] = cnt;
        }

        List<int[]> pairs = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = i + 1; j < m; j++) {
                int sameCorI = 0, sameWrI = 0, sameCorJ = 0, sameWrJ = 0;
                for (int k = 0; k < n; k++) {
                    char ai = answers[i].charAt(k);
                    char aj = answers[j].charAt(k);
                    char cor = correct.charAt(k);
                    boolean corI = ai == cor;
                    boolean corJ = aj == cor;
                    if (ai == aj) {
                        if (corI) sameCorI++;
                        else sameWrI++;
                        if (corJ) sameCorJ++;
                        else sameWrJ++;
                    }
                }
                if (sameCorI * 2 > correctCnt[i] &&
                        sameWrI * 2 > (n - correctCnt[i]) &&
                        sameCorJ * 2 > correctCnt[j] &&
                        sameWrJ * 2 > (n - correctCnt[j])) {
                    pairs.add(new int[]{i + 1, j + 1});
                }
            }
        }

        writer.write(String.valueOf(pairs.size()));
        writer.newLine();
        for (int[] p : pairs) {
            writer.write(p[0] + " " + p[1]);
            writer.newLine();
        }

        reader.close();
        writer.close();
    }
}