//package Lab3;
import java.io.*;
import java.util.*;

public class C {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        long a = Long.parseLong(st.nextToken());
        long b = Long.parseLong(st.nextToken());
        long v = 107;

        long val = fastPow(a, b, v);

        pw.println(val);
        pw.flush();
    }

    public static long fastPow(long a, long b, long v) {
        long result = 1; // the answer being built; 1 is the neutral start for multiplication

        while(b > 0) { // each iteration handles one bit of b, lowest bit first

            // Is the current bit of b a 1?
            // 'a' right now holds a^(2^k) (a^1, a^2, a^4, a^8, ...), not the original a.
            // Only the powers whose bit is 1 belong in the answer, so this 'if' filters them.
            // If we multiplied every time, we'd get a^(1+2+4+...) instead of a^b.
            if(b % 2 != 0) {
                result *= a;
                result %= v; // reduce after every multiply so nothing overflows
            }

            // This must run EVERY iteration, not just when the bit is 1 or 0.
            // It moves 'a' to the next power (a^1 -> a^2 -> a^4 -> ...),
            // because the next bit is worth double the current one.
            a = (a * a) % v;

            b /= 2; // drop the lowest bit so the next bit becomes the lowest
        }
        return result;
    }
}

// Congo, no mistakes