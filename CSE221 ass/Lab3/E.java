package Lab3;
import java.util.*;
import java.io.*;

public class E {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int test = Integer.parseInt(br.readLine().trim());

        while (test-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            long a = Long.parseLong(st.nextToken());   // base of each term
            long n = Long.parseLong(st.nextToken());   // number of terms
            long m = Long.parseLong(st.nextToken());   // modulus

            // a % m up front keeps every later product small (fits in long)
            pw.println(series(a % m, n, m));
        }
        pw.flush();
    }

    // Returns S(n) = a^1 + a^2 + ... + a^n  (mod m)
    // Idea: walk the binary digits of n from left to right.
    // Each round doubles the number of terms; if the digit is 1,
    // one extra term is added. Total rounds = number of bits in n (~60 max).
    public static long series(long a, long n, long m) {
        long s = 0;          // s = current sum  S(k),  k = terms built so far
        long p = 1 % m;      // p = a^k  (k = 0 at start, so a^0 = 1)
                             // (1 % m keeps it correct when m = 1)

        // Loop over the bits of n, most significant (leftmost) first:
        //   bit = index of n's leftmost 1, then bit-1, ... down to 0
        // One round per binary digit — that is the entire "condition" of the loop.
        for (int bit = 63 - Long.numberOfLeadingZeros(n); bit >= 0; bit--) {

            // --- runs EVERY round (unconditional): DOUBLE ---
            // k becomes 2k: each old term gets a twin that is a^k times bigger,
            // so the whole sum multiplies by (1 + a^k) = (1 + p):
            //   S(2k) = S(k) * (1 + a^k)
            s = (s * ((1 + p) % m)) % m;

            // p must still equal a^k, and k just doubled, so square it:
            //   a^(2k) = (a^k)^2
            p = (p * p) % m;

            // --- the ONLY condition in the method ---
            // Look at the current binary digit of n:
            //   n >> bit  moves that digit to the end, & 1 erases the rest,
            //   so ((n >> bit) & 1) is exactly that digit (0 or 1).
            // If the digit is 1, n needs 2k + 1 terms, not 2k —
            // so ONE extra term must be added:
            if (((n >> bit) & 1) == 1) {
                p = (p * a) % m;      // p = a^(2k) * a = a^(2k+1)  (the new term)
                s = (s + p) % m;      // add that term: S(2k+1) = S(2k) + a^(2k+1)
            }
            // if the digit is 0, the if is skipped — doubling alone was correct.
        }

        // After the last round, k = n (all digits of n were processed),
        // so s now holds S(n) mod m.
        return s;
    }
}

// Mistake:
// 1. p comes before s
// 2. brackets and mods