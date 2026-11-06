package Lab2;   // remove this line if the judge complains about the package
import java.util.*;
import java.io.*;

/*
 IDEA: split the array into at most m parts so that the BIGGEST part sum is as small as possible.
 Instead of trying splits directly, we guess the answer ("largest allowed part sum")
 and check whether that guess is achievable. The check is monotonic:
 if a limit X works, every bigger limit works too, so we can binary search on the answer.
*/
public class G {
    public static void main (String[] args) throws Exception {
        // fast input / output (N is up to 2*10^5)
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        // line 1: n = array size, m = max number of parts allowed
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        // line 2: the array. Track the max element and the total sum while reading,
        // since they become the boundaries of the binary search
        st = new StringTokenizer(br.readLine());
        int max = Integer.MIN_VALUE;
        long sum = 0;                  // long: total can reach 2*10^11, too big for int
        int[] arr = new int[n];
        for(int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            sum += arr[i];
            if(arr[i] > max) {
                max = arr[i];
            }
        }

        // SEARCH RANGE for the answer:
        // smallest possible = max element (every element must fit in some part)
        // largest possible  = total sum   (everything in a single part)
        long left = max;
        long right = sum;
        long res = right;              // best valid limit found so far

        // binary search for the SMALLEST limit that works
        while(left <= right) {
            long mid = left + (right - left) / 2;   // candidate limit

            if(canSplit(mid, arr, m)) {
                res = mid;             // mid works, remember it
                right = mid - 1;       // try for something smaller
            }
            else {
                left = mid + 1;        // mid is too small, need a bigger limit
            }
        }

        pw.print(res);
        pw.flush();                    // without flush, nothing gets printed
    }

    /*
     Can the array be split into at most m parts where no part's sum exceeds "large"?
     Greedy: keep filling the current part; when adding an element would break the limit,
     close that part and start a new one beginning with that element.
     Greedy packs as much as possible per part, so it uses the fewest parts possible.
    */
    public static boolean canSplit(long large, int[] arr, int m) {
        long subArray = 0;             // parts CLOSED so far (the last unfinished part isn't counted yet)
        long curSum = 0;               // sum of the part being built

        for(int i = 0; i < arr.length; i++) {
            curSum += arr[i];          // try adding arr[i] to the current part
            if(curSum > large) {       // doesn't fit
                subArray += 1;         // close the current part (without arr[i])
                curSum = arr[i];       // arr[i] starts the next part
            }
        }
        // +1 for the final part, which never triggered the if so was never counted
        return subArray + 1 <= m;
    }
}

/*
 SIMULATION: arr = [1, 2, 3, 4, 5], m = 3
 search range: left = 5 (max), right = 15 (sum)

 mid=10 -> [1 2 3 4]=10 fits, adding 5 gives 15 > 10, close. [5].
           2 parts <= 3 -> works. res=10, right=9
 mid=7  -> [1 2 3]=6, adding 4 gives 10 > 7, close. [4], adding 5 gives 9 > 7, close. [5].
           3 parts <= 3 -> works. res=7, right=6
 mid=5  -> [1 2]=3, adding 3 gives 6 > 5, close. [3], adding 4 gives 7 > 5, close. [4], adding 5 gives 9 > 5, close. [5].
           4 parts > 3 -> fails. left=6
 mid=6  -> [1 2 3]=6 (not > 6, fits), adding 4 gives 10 > 6, close. [4], adding 5 gives 9 > 6, close. [5].
           3 parts <= 3 -> works. res=6, right=5

 left (6) > right (5) -> stop. Output: 6
*/