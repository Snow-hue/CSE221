import java.io.*;
import java.util.*;

public class E {
     public static void main(String[] args)throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int nodes = Integer.parseInt(st.nextToken());
        int e = Integer.parseInt(st.nextToken());
        int[] start = new int[e];
        int[] end = new int[e];
        int[] in = new int[nodes + 1];
        int[] out = new int[nodes + 1];
 
        // start vertexes input
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < e; i++) {
            start[i]=Integer.parseInt(st.nextToken());
        }

        // end vertexes along with in and out degree management 
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < e; i++) {
            end[i]=Integer.parseInt(st.nextToken());
            out[start[i]]++;
            in[end[i]]++;
        }

        // output
        for(int i = 1; i <= nodes; i++) {
            pw.print((in[i] - out[i])+" ");
        }

        pw.flush();
    }
}
