package Lab2;
import java.io.*;
import java.util.*;

public class B {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int target = Integer.parseInt(st.nextToken());

        StringTokenizer arr = new StringTokenizer(br.readLine());
        int[] arr1 = new int[n];

        for(int i = 0; i < n; i++) {
          arr1[i] = Integer.parseInt(arr.nextToken());
        }

        StringTokenizer arrr = new StringTokenizer(br.readLine());
        int[] arr2 = new int[m];

        for(int i = 0; i < m; i++) {
          arr2[i] = Integer.parseInt(arrr.nextToken());
        }

        int i = 0;
        int j = arr2.length - 1;
        int idx1 = -1;
        int idx2 = -1;
        int bestDiff = Integer.MAX_VALUE;

        while(i < arr1.length && j >= 0) {
          int sum = arr1[i] + arr2[j];
          int diff = Math.abs(sum - target);

          if(diff < bestDiff) {
            bestDiff = diff;
            idx1 = i + 1;
            idx2 = j + 1;
          }

          if(sum == target) {
            idx1 = i + 1; // these two lines are unnecesary
            idx2 = j + 1;
            break;
          }
          else if(sum < target) {
            i++;
          }
          else {
            j--;
          }
        }
        pw.println(idx1 + " " + idx2);

        pw.flush();
    }
    
}
