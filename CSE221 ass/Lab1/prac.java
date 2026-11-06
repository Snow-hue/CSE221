package Lab1;
import java.io.*;
import java.util.*;

public class prac {
   public static void main(String[] args) throws Exception{
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    PrintWriter pw = new PrintWriter(System.out);
    StringTokenizer s = new StringTokenizer(br.readLine());
    int n = Integer.parseInt(s.nextToken());
    int m = Integer.parseInt(s.nextToken());
    StringTokenizer st = new StringTokenizer(br.readLine());
    int[] arr = new int[n];

    for(int i = 0; i < n; i++) {
       arr[i] = Integer.parseInt(st.nextToken());
    }
    
    for(int i = 0; i < n-1; i++) {
        int max = i;
        for(int j = i+1; j < n; j++) {
           if(arr[j] > arr[max]) {
            max = j;
           }
        }
        if(max != i) {
            int temp = arr[max];
            arr[max] = arr[i];
            arr[i] = temp;
        }
    }
    StringBuilder ops = new StringBuilder();
    int check = m-1;
    for(int i = 0; i < n; i++) {
         if(arr[i] == check) {
            check--;
         }
         else {
            ops.append(check + " ");
            check--;
            i--;
         }
    }
    if(arr[n-1] != 0) ops.append(check + " ");
    pw.println(ops);
    pw.flush();
    }
   }
