import java.util.*; // needed for StringTokenizer
import java.io.*;   // needed for BufferedReader / PrintWriter

public class G {

    // Returns the gcd of a and b (Euclid's algorithm).
    // If it returns 1, the two numbers are coprime -> they get an edge.
    static int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b; // remainder
            a = b;         // old b becomes the new a
            b = t;         // remainder becomes the new b
        }
        return a;          // when b hits 0, a is the gcd
    }

    public static void main(String[] args) throws Exception {
        // fast input / output
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        // read the first line "N Q" and split it into two numbers
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken()); // number of nodes
        int Q = Integer.parseInt(st.nextToken()); // number of queries

        // adj[i] = row of boxes holding node i's neighbors
        // N+1 rows so node numbers 1..N work directly (row 0 is unused)
        // N columns because a node has at most N-1 neighbors
        int[][] adj = new int[N + 1][N];

        // cnt[i] = the "finger" for row i:
        //   while filling -> index of the next empty box in adj[i]
        //   after filling -> how many neighbors node i has
        int[] cnt = new int[N + 1];

        // ---------- PHASE 1: build the table (runs once) ----------
        for (int i = 1; i <= N; i++) {          // i = whose list we are building
            for (int j = 1; j <= N; j++) {      // j = candidate neighbor
                // i != j : a node is not its own neighbor
                // gcd == 1 : the rule from the problem
                if (i != j && gcd(i, j) == 1) {
                    // put j in the box under the finger, then move the finger right
                    // same as: adj[i][cnt[i]] = j;  cnt[i] = cnt[i] + 1;
                    adj[i][cnt[i]++] = j;
                    // j only goes up (1,2,3,...), so each list ends up sorted
                }
            }
        }

        // ---------- PHASE 2: answer queries (each is just a lookup) ----------
        StringBuilder sb = new StringBuilder(); // collect all answers, print once (fast)
        while (Q-- > 0) {                       // runs Q times
            st = new StringTokenizer(br.readLine()); // read one query line "X K"
            int X = Integer.parseInt(st.nextToken()); // which node
            int K = Integer.parseInt(st.nextToken()); // which smallest neighbor (1-indexed)

            if (K > cnt[X]) {
                // node X has fewer than K neighbors, so the K-th doesn't exist
                // (also covers N=1 and huge K like 10^6)
                sb.append(-1);
            } else {
                // K counts from 1, array slots count from 0, so use K-1
                sb.append(adj[X][K - 1]);
            }
            sb.append('\n'); // one answer per line
        }

        pw.print(sb); // print everything at once
        pw.close();   // flush so the output actually shows up
    }
}