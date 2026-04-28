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

        char[][] field = new char[10][10];
        int total = 0;
        for (int i = 0; i < 10; i++) {
            String line = reader.readLine();
            field[i] = line.toCharArray();
            for (int j = 0; j < 10; j++) {
                if (field[i][j] == '#') total++;
            }
        }
        if (total != 20) {
            writer.write("NO");
            reader.close();
            writer.close();
            return;
        }

        int[][] comp = new int[10][10];
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                comp[i][j] = -1;
            }
        }

        int[] countLen = new int[5];
        int compId = 0;
        int[] dr = {0, 0, 1, -1};
        int[] dc = {1, -1, 0, 0};

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (field[i][j] == '#' && comp[i][j] == -1) {
                    List<int[]> cells = new ArrayList<>();
                    List<int[]> stack = new ArrayList<>();
                    stack.add(new int[]{i, j});
                    comp[i][j] = compId;
                    while (!stack.isEmpty()) {
                        int[] cur = stack.remove(stack.size() - 1);
                        cells.add(cur);
                        int r = cur[0], c = cur[1];
                        for (int d = 0; d < 4; d++) {
                            int nr = r + dr[d];
                            int nc = c + dc[d];
                            if (nr >= 0 && nr < 10 && nc >= 0 && nc < 10 &&
                                    field[nr][nc] == '#' && comp[nr][nc] == -1) {
                                comp[nr][nc] = compId;
                                stack.add(new int[]{nr, nc});
                            }
                        }
                    }

                    int minR = 10, maxR = -1, minC = 10, maxC = -1;
                    for (int[] cell : cells) {
                        int r = cell[0], c = cell[1];
                        if (r < minR) minR = r;
                        if (r > maxR) maxR = r;
                        if (c < minC) minC = c;
                        if (c > maxC) maxC = c;
                    }
                    int len;
                    if (minR == maxR) {
                        len = maxC - minC + 1;
                        if (len != cells.size()) {
                            writer.write("NO");
                            reader.close();
                            writer.close();
                            return;
                        }
                    } else if (minC == maxC) {
                        len = maxR - minR + 1;
                        if (len != cells.size()) {
                            writer.write("NO");
                            reader.close();
                            writer.close();
                            return;
                        }
                    } else {
                        writer.write("NO");
                        reader.close();
                        writer.close();
                        return;
                    }
                    if (len < 1 || len > 4) {
                        writer.write("NO");
                        reader.close();
                        writer.close();
                        return;
                    }
                    countLen[len]++;
                    compId++;
                }
            }
        }

        if (countLen[4] != 1 || countLen[3] != 2 || countLen[2] != 3 || countLen[1] != 4) {
            writer.write("NO");
            reader.close();
            writer.close();
            return;
        }

        int[] diagR = {-1, -1, 1, 1};
        int[] diagC = {-1, 1, -1, 1};
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (field[i][j] == '#') {
                    for (int d = 0; d < 4; d++) {
                        int ni = i + diagR[d];
                        int nj = j + diagC[d];
                        if (ni >= 0 && ni < 10 && nj >= 0 && nj < 10 && field[ni][nj] == '#') {
                            if (comp[ni][nj] != comp[i][j]) {
                                writer.write("NO");
                                reader.close();
                                writer.close();
                                return;
                            }
                        }
                    }
                }
            }
        }

        writer.write("YES");

        reader.close();
        writer.close();
    }
}