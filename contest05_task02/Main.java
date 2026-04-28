import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        String s = reader.readLine();
        int n = s.length();
        int[] freq = new int[26];
        for (int i = 0; i < n; i++) {
            freq[s.charAt(i) - 'a']++;
        }
        int Kmax = 0;
        for (int f : freq) {
            Kmax = Math.max(Kmax, f);
        }

        if (Kmax == 1) {
            writer.write(String.valueOf(n));
        } else {
            int left = 1, right = n / Kmax;
            int ans = 1;
            while (left <= right) {
                int mid = (left + right + 1) / 2;
                if (check(mid, s, Kmax)) {
                    ans = mid;
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
            writer.write(String.valueOf(ans));
        }

        reader.close();
        writer.close();
    }

    static class Pair {
        long first, second;
        Pair(long f, long s) { first = f; second = s; }
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Pair pair = (Pair) o;
            return first == pair.first && second == pair.second;
        }
        @Override
        public int hashCode() {
            return Objects.hash(first, second);
        }
    }

    static boolean check(int L, String s, int Kmax) {
        int n = s.length();
        int base = 91138233;
        int mod1 = 1_000_000_007;
        int mod2 = 1_000_000_009;

        long[] pow1 = new long[L + 1];
        long[] pow2 = new long[L + 1];
        pow1[0] = pow2[0] = 1;
        for (int i = 1; i <= L; i++) {
            pow1[i] = (pow1[i - 1] * base) % mod1;
            pow2[i] = (pow2[i - 1] * base) % mod2;
        }

        long[] h1 = new long[n + 1];
        long[] h2 = new long[n + 1];
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a' + 1;
            h1[i + 1] = (h1[i] * base + c) % mod1;
            h2[i + 1] = (h2[i] * base + c) % mod2;
        }

        Map<Pair, List<Integer>> map = new HashMap<>();
        for (int i = 0; i <= n - L; i++) {
            long v1 = (h1[i + L] - h1[i] * pow1[L] % mod1 + mod1) % mod1;
            long v2 = (h2[i + L] - h2[i] * pow2[L] % mod2 + mod2) % mod2;
            Pair key = new Pair(v1, v2);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(i);
        }

        for (List<Integer> list : map.values()) {
            int cnt = 1;
            int last = list.get(0);
            for (int j = 1; j < list.size(); j++) {
                int pos = list.get(j);
                if (pos >= last + L) {
                    cnt++;
                    last = pos;
                    if (cnt >= Kmax) return true;
                }
            }
        }
        return false;
    }
}