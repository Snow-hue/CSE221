package Lab2;
import java.io.*;
import java.util.*;

public class C {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        
        int n1 = Integer.parseInt(br.readLine());
        int[] arr1 = new int[n1];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n1; i++) {
           arr1[i] = Integer.parseInt(st.nextToken());
        }

        int n2 = Integer.parseInt(br.readLine());
        int[] arr2 = new int[n2];
        StringTokenizer st2 = new StringTokenizer(br.readLine());
        for(int i = 0; i < n2; i++) {
           arr2[i] = Integer.parseInt(st2.nextToken());
        }

        int i = 0;
        int j = 0;
        int k = 0;
        int size = n1 + n2;
        int[] newArr = new int[size];

        while(i < arr1.length && j < arr2.length) {
           if(arr1[i] <= arr2[j]) {
            newArr[k] = arr1[i];
            i++;
           }
           else {
            newArr[k] = arr2[j];
            j++;
           }
           k++;
        }
        while(i < arr1.length) {
            newArr[k] = arr1[i];
            k++;
            i++;
        }
        while(j < arr2.length) {
            newArr[k] = arr2[j];
            k++;
            j++;
        }
        for(int me = 0; me < size; me++) {
            pw.print(newArr[me] + " ");
        }
        pw.flush();
    }
}
