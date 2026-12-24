import java.io.*;
import java.util.*;

// Разворот полных блоков списка
public class Main {
    static class Node {
        final int value;
        Node next;
        Node(int value) { this.value = value; }
    }

    public static void main(String[] args) throws IOException {
        int n = read(), k = read();
        Node head = null, tail = null;
        for (int i = 0; i < n; i++) {
            Node node = new Node(read());
            if (tail == null) head = node;
            else tail.next = node;
            tail = node;
        }

        Node current = head, previousTail = null;
        for (int remaining = n; remaining >= k; remaining -= k) {
            Node first = current, prev = null;
            for (int i = 0; i < k; i++) {
                Node next = current.next;
                current.next = prev;
                prev = current;
                current = next;
            }
            if (previousTail == null) head = prev;
            else previousTail.next = prev;
            first.next = current;
            previousTail = first;
        }

        PrintWriter out = new PrintWriter(System.out);
        for (Node p = head; p != null; p = p.next) {
            out.print(p.value);
            out.print(p.next == null ? '\n' : ' ');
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
