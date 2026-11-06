package Lab2;
import java.io.*;
import java.util.*;

public class A {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer inp = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(inp.nextToken());
        int target = Integer.parseInt(inp.nextToken());

        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] arr = new int[n];
        Integer[] idx = new Integer[n];
        for(int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            idx[i] = i;
        }

        boolean found = false;
        int left = 0;
        int right = arr.length - 1;
        StringBuilder ops = new StringBuilder();

        Arrays.sort(idx, (a, b) -> Integer.compare(arr[a], arr[b]));
        
        while(left < right) {
            int sum = arr[idx[left]] + arr[idx[right]];

            if(sum == target) {
                ops.append(idx[left] + 1).append(" ").append(idx[right] + 1);
                found = true;
                break;
            }
            else if(sum < target) {
                left++;
            }
            else {
                right--;
            }
        }
        
        if(found) {
            pw.println(ops);
        }
        else {
            pw.println(-1);
        }
        pw.flush();
    }
}
