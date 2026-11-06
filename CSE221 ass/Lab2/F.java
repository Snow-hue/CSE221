package Lab2;   // MISTAKE-ish: remove this line if you compile in the terminal with java
import java.io.*;
import java.util.*;

public class F {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        // ---------- INPUT ----------
        // line 1: n = array size, q = number of queries
        StringTokenizer ip = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(ip.nextToken());
        int q = Integer.parseInt(ip.nextToken());

        // line 2: the sorted array
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] arr = new int[n];
        for(int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        // ---------- ANSWER EACH QUERY ----------
        // Idea: array is sorted, so values in [x, y] form ONE block.
        //   l = first index where arr[i] >= x   (block starts here)
        //   r = first index where arr[i] >  y   (block ends just before here)
        //   answer = r - l
        for (int i = 0; i < q; i++) {
            // MISTAKE I made earlier: reusing an old tokenizer. Each query line
            // needs a fresh StringTokenizer, which you did correctly here.
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());

            int left = 0;
            int right = n;   // MISTAKE (fixed): was n - 1. It must be n, because the
                             // answer can be "n" when NO element qualifies
                             // (e.g. query [1,100] -> first value > 100 doesn't exist).
            int r, l;

            // ----- search 1: first index with arr[mid] >= x -----
            while(left < right) {
                int mid = left + (right-left)/2;  // MISTAKE (fixed): was (right-left)/2,
                                                  // which is a size, not a position.
                                                  // Must add left back.
                if(arr[mid] >= x) {
                    right = mid;       // mid is big enough: it MIGHT be the first, keep it, look left
                }
                else {
                    left = mid + 1;    // mid is too small: skip it, look right
                }
                // MISTAKE (fixed): earlier these two branches were swapped, and
                // earlier versions tested arr[left]/arr[right] instead of arr[mid].
            }
            l = right;   // left == right here, so either works

            // ----- reset before search 2 -----
            // MISTAKE (fixed): without this reset, left == right already,
            // so the second loop never runs.
            left = 0;
            right = n;

            // ----- search 2: first index with arr[mid] > y -----
            while(left < right) {
                int mid = left + (right-left)/2;
                if(arr[mid] > y) {
                    right = mid;       // mid is past the range: might be the first one, keep it
                }
                else {
                    left = mid + 1;  // mid is still inside/below the range: skip it
                                       // (tidy: the double ;; is harmless, remove one)
                }
            }
            r = right;

            pw.println(r - l);   // count of values between x and y
        }
        pw.flush();   // IMPORTANT: PrintWriter prints nothing until you flush

        // BIGGEST early mistake: moving left++ / right-- one step at a time.
        // That is O(n) per query -> 10^5 * 10^5 = 10^10 steps, too slow.
        // Binary search halves the range each step: O(log n) per query.
    }
}

/* ================= SIMULATION =================
   Array: index  0   1   2   3   4
          value 10  20  20  45  79      (n = 5)

   ---- Query [20, 50] ----
   Search 1 (first a[i] >= 20):
     left=0 right=5 mid=2  a[2]=20 >= 20 yes -> right=2
     left=0 right=2 mid=1  a[1]=20 >= 20 yes -> right=1
     left=0 right=1 mid=0  a[0]=10 >= 20 no  -> left=1
     left=1 right=1 stop   -> l = 1
   Search 2 (first a[i] > 50):
     left=0 right=5 mid=2  a[2]=20 > 50 no  -> left=3
     left=3 right=5 mid=4  a[4]=79 > 50 yes -> right=4
     left=3 right=4 mid=3  a[3]=45 > 50 no  -> left=4
     left=4 right=4 stop   -> r = 4
   Print r - l = 4 - 1 = 3   (values 20, 20, 45)

   ---- Query [1, 100] ----
   Search 1 (first a[i] >= 1): everything qualifies, so it ends at l = 0
   Search 2 (first a[i] > 100): nothing qualifies, so left keeps moving right
     left=0 right=5 mid=2  no -> left=3
     left=3 right=5 mid=4  no -> left=5
     stop -> r = 5   (this is why right must start at n, not n-1)
   Print r - l = 5 - 0 = 5

   Full sample output: 3, 4, 5
================================================ */ 