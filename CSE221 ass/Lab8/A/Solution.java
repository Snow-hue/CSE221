package Lab8.A;
import java.util.*;
import java.io.*;

public class Solution {
    static int[] p, size;

    static int find(int x) {
        return p[x] == x ? x : (p[x] = find(p[x]));
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        p = new int[n + 1];
        size = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            p[i] = i;
            size[i] = 1;
        }

        while (k-- > 0) {
            st = new StringTokenizer(br.readLine());
            int a = find(Integer.parseInt(st.nextToken()));
            int b = find(Integer.parseInt(st.nextToken()));

            if (a != b) {
                if (size[a] < size[b]) {
                    int t = a; a = b; b = t;
                }
                p[b] = a;
                size[a] += size[b];
            }
            pw.println(size[a]);
        }
        pw.flush();
    }
}
