import java.io.*;
import java.util.*;

// Порядок этапов — топологическая сортировка с минимумом
public class Main {
    public static void main(String[] args) throws IOException {
        int n = read(), m = read();
        int[] degree = new int[n + 1];
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++) graph.add(new ArrayList<>());
        while (m-- > 0) {
            int u = read(), v = read();
            graph.get(u).add(v);
            degree[v]++;
        }
        PriorityQueue<Integer> ready = new PriorityQueue<>();
        for (int i = 1; i <= n; i++) if (degree[i] == 0) ready.add(i);
        StringJoiner out = new StringJoiner(" ");
        int done = 0;
        while (!ready.isEmpty()) {
            int u = ready.remove();
            out.add(Integer.toString(u));
            done++;
            for (int v : graph.get(u)) if (--degree[v] == 0) ready.add(v);
        }
        System.out.println(done == n ? out.toString() : "-1");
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
}
