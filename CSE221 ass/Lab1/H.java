package Lab1;
import java.util.*;
import java.io.*;

public class H {
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int test = Integer.parseInt(br.readLine().trim());
        int n = test;                       // changed: save the size
        String[] names = new String[n];
        String[] place = new String[n];
        String[] time = new String[n];
        int idx = 0;

        while(test-- > 0) {
            StringTokenizer s = new StringTokenizer(br.readLine());
            for(int i = 0; i < 7; i++) {
                String val = s.nextToken();
                if(i == 0) {
                    names[idx] = val;
                }
                else if(i == 4) {
                    place[idx] = val;
                }
                else if(i == 6) {
                    time[idx] = val;
                }
            }
            idx++;
        }
        // sorting part
         Integer[] order = new Integer[n];              
        for (int i = 0; i < n; i++) order[i] = i;       

        Arrays.sort(order, (x, y) -> {
            if(!(names[x]).equals(names[y])) {
                return names[x].compareTo(names[y]); //earlier firsst
            }
            if(!(time[x]).equals(time[y])) {
                return time[y].compareTo(time[x]); // latest fast
            }
            return x - y;
        });
        
        for(int i = 0; i < n; i++) {                   
            int k = order[i];
            pw.println(names[k] + " will departure for " + place[k] + " at " + time[k]);
        }
        pw.flush();
    }
}