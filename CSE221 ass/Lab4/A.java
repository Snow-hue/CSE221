import java.util.*;
import java.io.*;

public class A {
    public static void main(String[] arg) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int v = Integer.parseInt(st.nextToken());
        int e = Integer.parseInt(st.nextToken());

        int[][] arr = new int[v][v];
        for(int i = 0; i < e; i++) {
            st = new StringTokenizer(br.readLine());
            int out = Integer.parseInt(st.nextToken());
            int in = Integer.parseInt(st.nextToken());
            int weight = Integer.parseInt(st.nextToken());
            arr[out - 1][in - 1] = weight;
        }
        for(int oneD[] : arr) {
           for(int elem : oneD) {
            pw.print(elem + " ");
           }
           pw.println();
        }
        pw.flush();
    }
}