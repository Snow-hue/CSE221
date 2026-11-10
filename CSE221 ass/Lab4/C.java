import java.util.*;
import java.io.*;

public class C {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int v = Integer.parseInt(br.readLine());
        int[][] mat = new int[v][v];

        for(int i = 0; i < v; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int count = Integer.parseInt(st.nextToken());
            while(count-- > 0) {
                int j = Integer.parseInt(st.nextToken());
                mat[i][j] = 1;
            }
        }
        for(int arr[] : mat) {
            for(int elem : arr) {
                pw.print(elem + " ");
            }
            pw.println();
        }
        pw.flush();
    }
}
