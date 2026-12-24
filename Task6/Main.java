import java.io.*;
import java.util.*;

// Неизвестный алфавит — ограничения по соседним словам
public class Main {
    public static void main(String[] args) throws IOException {
        int n = read(), k = read();
        boolean[][] edge = new boolean[k][k];
        int[] degree = new int[k];
        String prev = word();
        for (int i = 1; i < n; i++) {
            String s = word();
            int j = 0, limit = Math.min(prev.length(), s.length());
            while (j < limit && prev.charAt(j) == s.charAt(j)) j++;
            if (j < limit) {
                int u = prev.charAt(j) - 'a', v = s.charAt(j) - 'a';
                if (!edge[u][v]) degree[v]++;
                edge[u][v] = true;
            } else if (prev.length() > s.length()) {
                System.out.println("IMPOSSIBLE");
                return;
            }
            prev = s;
        }
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < k; i++) {
            int u = 0;
            while (u < k && degree[u] != 0) u++;
            if (u == k) {
                System.out.println("IMPOSSIBLE");
                return;
            }
            degree[u] = -1;
            out.append((char) ('a' + u));
            for (int v = 0; v < k; v++) if (edge[u][v]) degree[v]--;
        }
        System.out.println(out);
    }

    private static final BufferedInputStream input = new BufferedInputStream(System.in);

    static long number() throws IOException {
        int c;
        do {
            c = input.read();
            if (c == -1) throw new EOFException();
        } while (c <= 32);
        boolean negative = c == '-';
        if (negative) c = input.read();
        long x = 0;
        while (c >= '0' && c <= '9') {
            x = x * 10 + c - '0';
            c = input.read();
        }
        return negative ? -x : x;
    }

    static int read() throws IOException {
        return (int) number();
    }

    static String word() throws IOException {
        int c;
        do {
            c = input.read();
            if (c == -1) throw new EOFException();
        } while (c <= 32);
        StringBuilder s = new StringBuilder();
        while (c > 32) {
            s.append((char) c);
            c = input.read();
        }
        return s.toString();
    }
}
