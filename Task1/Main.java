import java.io.*;
import java.util.*;

// Разворот списка на месте
public class Main {
    static class Node {
        final int value;
        Node next;
        Node(int value) { this.value = value; }
    }

    public static void main(String[] args) throws IOException {
        int n = read();
        Node head = null, tail = null;
        for (int i = 0; i < n; i++) {
            Node node = new Node(read());
            if (tail == null) head = node;
            else tail.next = node;
            tail = node;
        }

        Node prev = null;
        while (head != null) {
            Node next = head.next;
            head.next = prev;
            prev = head;
            head = next;
        }
        head = prev;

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
