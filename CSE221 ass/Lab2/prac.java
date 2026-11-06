package Lab2;
import java.io.*;
import java.util.*;

public class prac {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        long max = -1;

        st = new StringTokenizer(br.readLine());
        int[] arr1 = new int[n];
        for(int i = 0; i < n; i++) {
            arr1[i] = Integer.parseInt(st.nextToken());
            max = Math.max(arr1[i], max);
        }

        st = new StringTokenizer(br.readLine());
        int[] arr2 = new int[m];
        for(int i = 0; i < m; i++) {
            arr2[i] = Integer.parseInt(st.nextToken());
            max = Math.max(arr2[i], max);
        }

        long[] countArr = new long[(int)max + 1];

        int l = 0;
        int r = 0;
        StringBuilder ops = new StringBuilder();
        while(l < n && r < m) {
            if(arr1[l] < arr2[r]) {
                l++;
            }
            else if(arr1[l] > arr2[r]) {
                r++;
            }
            else {
                if(countArr[arr1[l]] == 0) {
                    ops.append(arr1[l]).append(" ");
                }
                countArr[arr1[l]] += 1;
                l++;
                r++;
            }
        }
        pw.println(ops);
        pw.flush();
    }
}