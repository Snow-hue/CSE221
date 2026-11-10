import java.util.*;
import java.io.*;

public class B {
    public static void main(String[] arg) throws Exception {
       BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
       PrintWriter pw = new PrintWriter(System.out);
       StringTokenizer st = new StringTokenizer(br.readLine());
       int v = Integer.parseInt(st.nextToken());
       int e = Integer.parseInt(st.nextToken());

       // Input format: line 1 = all start vertices, line 2 = all destinations,
       // line 3 = all weights. So I read 3 whole lines, one tokenizer each.
       st = new StringTokenizer(br.readLine());   // start vertices
       StringTokenizer st1 = new StringTokenizer(br.readLine());  // destinations
       StringTokenizer st2 = new StringTokenizer(br.readLine());  // weights

       // MISTAKE 1 (type): I first declared this as ArrayList<Integer>, which is a flat
       // list of ints, so adding a whole list to it gave a red squiggle.
       // Adjacency list = a list OF lists, so the type is ArrayList<ArrayList<Integer>>.
       ArrayList<ArrayList<Integer>> arr = new ArrayList<>();

       // MISTAKE 2 (off by one): the loop first ran i = 1..v, which creates only v lists
       // (indices 0..v-1). But I index by the vertex number directly (arr.get(startV)),
       // so vertex v would crash with IndexOutOfBoundsException.
       // Running 0..v makes v+1 lists, so indices 1..v are valid (index 0 is just unused).
       for(int i = 0; i <= v; i++) {
        arr.add(new ArrayList<>());
       }

       for(int i = 0; i < e; i++) {
        int startV = Integer.parseInt(st.nextToken());
        int destV = Integer.parseInt(st1.nextToken());
        int w = Integer.parseInt(st2.nextToken());
        // Store neighbor and weight back to back: [dest, w, dest, w, ...]
        // That's why the print loop below steps by 2.
        arr.get(startV).add(destV);
        arr.get(startV).add(w);
       }

       // MISTAKE 3 (start index): the print loop first started at i = 0, but vertex 0
       // doesn't exist (vertices are 1..v), so it printed an extra "0: " line.
       for(int i = 1; i <= v; i++) {
        pw.print(i + ": ");
        // j += 2 because each neighbor takes 2 slots: (dest, weight)
        for(int j = 0; j < arr.get(i).size(); j+=2) {
          // MISTAKE 4 (wrong list): I first wrote arr.get(j) and arr.get(j + 1).
          // arr is the OUTER list (one entry per vertex), so that looked at other
          // vertices' lists instead of vertex i's numbers.
          // Fix: two gets chained. arr.get(i) = vertex i's list,
          // then .get(j) = neighbor and .get(j + 1) = its weight.
          pw.print("(" + arr.get(i).get(j) + "," + arr.get(i).get(j + 1) + ") ");
        }
        pw.println();  // newline after each vertex (the matrix code forgot this too,
                       // so all rows ran together on one line)
       }
       pw.flush();  // PrintWriter buffers output; without flush() nothing prints
    }
}
