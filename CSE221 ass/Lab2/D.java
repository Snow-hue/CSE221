package Lab2;
import java.io.*;
import java.util.*;

public class D {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer info = new StringTokenizer(br.readLine());
        int size = Integer.parseInt(info.nextToken());
        int k = Integer.parseInt(info.nextToken());

        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] arr = new int[size];
        for(int i = 0; i < size; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int right = 0;
        int left = 0;
        int best = 0;
        long sum = 0;

        for(right = 0; right < size; right++) {
            sum += arr[right];
            while(left <= right && k < sum) {
                sum -= arr[left];
                left++;
            }
            best = Math.max(best, right - left + 1);
        }
        pw.println(best);
        pw.flush();
    }
}
 