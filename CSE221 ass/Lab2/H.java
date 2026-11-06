package Lab2;
import java.util.*;
import java.io.*;

public class H {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        // First line: n = number of ropes, k = pieces needed.
        // k can be up to 10^18, so it must be a long (int would overflow).
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        long k = Long.parseLong(st.nextToken());

        // Second line: rope lengths. Track the longest one too,
        // since no piece can be longer than the longest rope.
        st = new StringTokenizer(br.readLine());
        arr = new int[n];
        int max = 0;
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            max = Math.max(max, arr[i]);
        }

        // Binary search on the ANSWER (the piece length), not on array indices.
        // Smallest valid length is 1, largest possible is the longest rope.
        long left = 1;
        long right = max;
        long ans = -1; // stays -1 if even length 1 can't give k pieces

        while (left <= right) {
            long mid = left + (right - left) / 2; // candidate length (avoids overflow)

            if (pieces(mid) >= k) {
                // mid works, so remember it, then try a LONGER length
                // (we want the maximum valid length).
                ans = mid;
                left = mid + 1;
            } else {
                // mid is too long (not enough pieces), so try shorter.
                right = mid - 1;
            }
        }

        pw.println(ans);
        pw.flush();
    }

    // Shared rope lengths, so pieces() can access them.
    static int[] arr;

    // Counts how many pieces of length `len` we can cut from all ropes.
    // Integer division throws away the leftover part of each rope:
    // e.g. a rope of 6 with len 4 gives 6 / 4 = 1 piece.
    // cnt is a long because the total can reach about 2 * 10^14.
    static long pieces(long len) {
        long cnt = 0;
        for (int x : arr) {
            cnt += x / len;
        }
        return cnt;
    }
}