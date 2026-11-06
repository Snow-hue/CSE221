import java.io.*;
import java.util.*;

public class F {
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int size = Integer.parseInt(br.readLine());
        int[] arr = new int[size];
        StringTokenizer st = new StringTokenizer(br.readLine());

        for(int i = 0; i < size; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        
        for(int i = 0; i < size - 1; i++) {
            for(int j = i+1; j < size; j++) {
                if((arr[i] % 2 == 0 && arr[j] % 2 == 0)||(arr[i] % 2 != 0 && arr[j] % 2 != 0)) {
                int minidx = i;

                if(arr[minidx] > arr[j] ) {
                  int temp = arr[minidx];
                  arr[minidx] = arr[j];
                  arr[j] = temp;
                }

                }
                else {
                    break;
                }
            }
        }
        StringBuilder answer = new StringBuilder();
        for(int i = 0; i < size; i++) {
            answer.append(arr[i]).append(" ");
        }
        pw.println(answer);
        pw.flush();
    }
}