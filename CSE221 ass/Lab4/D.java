import java.io.*;
import java.util.*;

public class D {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int v = Integer.parseInt(st.nextToken());
        int e = Integer.parseInt(st.nextToken());

        StringTokenizer s = new StringTokenizer(br.readLine());
        StringTokenizer ed = new StringTokenizer(br.readLine());

        // count start edges
        int[] start = new int[e];
        for(int i = 0; i < e; i++) {
            start[i] = Integer.parseInt(s.nextToken());
        }

        // count end edges
        int[] end = new int[e];
        for(int i = 0; i < e; i++) {
            end[i] = Integer.parseInt(ed.nextToken());
        }

        // count degree of each node / vertices
        int[] edges = new int[v + 1];
        for(int i = 0; i < e; i++) {
            edges[start[i]]++;
            edges[end[i]]++;
        }
        
        // counting odd count - how many times each edge occurs for each node
        int odd = 0;
        for(int i = 1; i <= v; i++) {
            if(edges[i] % 2 != 0) {
                odd++;
            }
        }

        // how many odds can be there until it breaks eulerian rule
        if(odd == 2 || odd == 0) {
            pw.println("YES");
        }
        else {
            pw.println("NO");
        }
        pw.flush();
    }
}
