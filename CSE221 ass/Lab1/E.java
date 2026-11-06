package Lab1;
import java.io.*;
import java.util.*;

public class E {
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int size = Integer.parseInt(br.readLine());
        int[] arr = new int[size];
        
        StringTokenizer st = new StringTokenizer(br.readLine());

        for(int i = 0; i < arr.length; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        int moves = 0;
       StringBuilder ops = new StringBuilder();
       boolean changed = true;
       while(changed) {
        changed = false;
        for(int i = 0; i + 2 < arr.length; i++) {
            if(arr[i] > arr[i + 2]) {
                int temp = arr[i];
                arr[i] = arr[i+2];
                arr[i+2] = temp;
                ops.append(i+1).append(" ").append(i+3).append('\n');
                changed = true;
                moves++;
            }
        }
       }
       boolean sorted = true;
       for(int i = 0; i < arr.length - 1; i++) {
        if(arr[i] > arr[i+1]) {
            sorted = false;
            break;
        }
       }
 
       if(sorted) {
        pw.println("YES");
        pw.println(moves);
        pw.println(ops);
       }
       else {
        pw.println("NO");
       }
    pw.flush();
    }
}

