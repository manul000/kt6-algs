import java.io.*;
import java.util.*;

// Совместимость групп — по две вершины на человека
public class Main {
    static int[] parent, size;

    static int find(int x) {
        while (x != parent[x]) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    static void union(int a, int b) {
        a = find(a);
        b = find(b);
        if (a == b) return;
        if (size[a] < size[b]) {
            int tmp = a;
            a = b;
            b = tmp;
        }
        parent[b] = a;
        size[a] += size[b];
    }

    public static void main(String[] args) throws IOException {
        int n = read(), q = read();
        parent = new int[2 * n + 1];
        size = new int[parent.length];
        Arrays.fill(size, 1);
        for (int i = 1; i < parent.length; i++) parent[i] = i;
        PrintWriter out = new PrintWriter(System.out);

        boolean ok = true;
        while (q-- > 0) {
            int u = read(), v = read(), r = read();
            // Вершины i и i+n обозначают противоположные варианты.
            union(u, v + r * n);
            union(u + n, v + (1 - r) * n);
            ok &= find(u) != find(u + n);
            out.println(ok ? "YES" : "NO");
        }
        out.flush();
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
