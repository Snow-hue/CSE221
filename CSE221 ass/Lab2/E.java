package Lab2;   // remove this line if the judge complains about the package
import java.io.*;
import java.util.*;

public class E {
    public static void main(String[] args) throws Exception {
        // fast input (plain Scanner is too slow for N up to 2*10^5)
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        // line 1: n = array size, k = max distinct values allowed in a chunk
        StringTokenizer inp = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(inp.nextToken());
        int k = Integer.parseInt(inp.nextToken());

        // line 2: the array. Also track the biggest value so countArr is sized correctly
        int max = -1;
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] arr = new int[n];
        for(int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            if(arr[i] > max) {
                max = arr[i];
            }
        }

        // countArr[x] = how many copies of value x are inside the CURRENT window
        int[] countArr = new int[max + 1];
        int best = 0;   // longest valid window found so far (the answer)
        int left = 0;   // left edge of the window
        int dist = 0;   // number of different values currently inside the window

        // right = right edge of the window; each step tries to grow the window by one
        for(int right = 0; right < n; right++) {

            // ADD arr[right] to the window
            if(countArr[arr[right]] == 0) {
                dist++;                      // count was 0, so this is a brand new value
            }
            countArr[arr[right]] += 1;       // one more copy inside the window

            // too many distinct values -> shrink from the left until valid again
            while(dist > k && left <= right) {
                countArr[arr[left]] -= 1;    // one copy of arr[left] leaves the window
                if(countArr[arr[left]] == 0) {
                    dist--;                  // no copies remain, so the value is gone
                }
                left++;                      // move the left edge past it
            }

            // window is valid here; its length is right - left + 1
            best = Math.max(best, right - left + 1);
        }

        pw.println(best);
        pw.flush();   // without flush, nothing gets printed
    }
}

/*
 SIMULATION: arr = [6, 6, 5, 6, 1, 2], k = 2
 (window shown as the values between left and right)

 right=0 | add 6 | cnt{6:1}        | dist=1 | window [6]        | best=1
 right=1 | add 6 | cnt{6:2}        | dist=1 | window [6 6]      | best=2
 right=2 | add 5 | cnt{6:2,5:1}    | dist=2 | window [6 6 5]    | best=3
 right=3 | add 6 | cnt{6:3,5:1}    | dist=2 | window [6 6 5 6]  | best=4

 right=4 | add 1 | cnt{6:3,5:1,1:1} | dist=3 -> too many (3 > 2), shrink:
           remove arr[0]=6 -> cnt6=2, still there, dist=3, left=1
           remove arr[1]=6 -> cnt6=1, still there, dist=3, left=2
           remove arr[2]=5 -> cnt5=0, gone!,      dist=2, left=3
           window [6 1] | length 2 | best stays 4

 right=5 | add 2 | dist=3 -> too many, shrink:
           remove arr[3]=6 -> cnt6=0, gone!, dist=2, left=4
           window [1 2] | length 2 | best stays 4

 Output: 4
*/