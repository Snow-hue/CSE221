package Lab3;
import java.util.*;
import java.io.*;

public class B {
    static long inv;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        int size = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        ArrayList<Long> arr = new ArrayList<>(size);

        for(int i = 0; i < size; i++) {
            arr.add(Long.parseLong(st.nextToken()));
        }

        // Recursively sorts the array and counts valid pairs.
        ArrayList<Long> s = merge(arr);

        // The problem only requires the inversion count.
        pw.println(inv);

        pw.flush();
    }

    /*
     * MERGE SORT:
     * Divides the ArrayList into two halves recursively.
     * Once each half has at most one element, it starts merging.
     *
     * An ArrayList with 0 or 1 elements is already sorted.
     */
    public static ArrayList<Long> merge(ArrayList<Long> arr) {
        if(arr.size() <= 1) {
            return arr;
        }

        int mid = arr.size() / 2;

        // subList includes the starting index but excludes the ending index.
        // Left half: indices 0 to mid-1.
        ArrayList<Long> left = merge(new ArrayList<>(arr.subList(0, mid)));

        // Right half: indices mid to arr.size()-1.
        ArrayList<Long> right = merge(new ArrayList<>(arr.subList(mid, arr.size())));

        return ms(left, right);
    }

    /*
     * MERGE FUNCTION:
     *
     * 1. Counts valid pairs between the left and right halves.
     * 2. Merges both halves into one sorted ArrayList.
     *
     * We count BEFORE merging because we need the two
     * separate sorted halves to count cross-half pairs.
     *
     * Do not count inside the normal merge comparison.
     * Normal sorting compares left[i] with right[j],
     * while our problem compares left[i] with right[j]^2.
     */
    public static ArrayList<Long> ms(ArrayList<Long> left, ArrayList<Long> right) {
        inv += countPairs(left, right);

        // Capacity is not the same as size.
        // The ArrayList is initially empty, so we use add(), not set().
        ArrayList<Long> a = new ArrayList<>(left.size() + right.size());

        int i = 0;
        int j = 0;

        // Normal Merge Sort comparison.
        while(i < left.size() && j < right.size()) {
            if(left.get(i) <= right.get(j)) {
                a.add(left.get(i));
                i++;
            }
            else {
                a.add(right.get(j));
                j++;
            }
        }

        // Copy remaining elements from left.
        while(i < left.size()) {
            a.add(left.get(i));
            i++;
        }

        // Copy remaining elements from right.
        while(j < right.size()) {
            a.add(right.get(j));
            j++;
        }

        return a;
    }


    /*
     * COUNTS SPECIAL PAIRS:
     *
     * Condition:
     * left[i] > right[j] * right[j]
     *
     * Both left and right are already sorted.
     *
     * Since left is sorted, once we find the first element
     * greater than the square, all elements after it are valid.
     *
     * We use two separate traversals because squaring negative
     * numbers does not preserve their ascending order.
     *
     * Example:
     * right  = [-3, -2, -1, 1, 2, 3]
     * squares = [9, 4, 1, 1, 4, 9]
     */
    public static long countPairs(ArrayList<Long> left, ArrayList<Long> right) {
        long count = 0;

        // Find the number of negative elements.
        // Since right is sorted, all negative elements come first.
        //
        // Example:
        // right = [-3, -2, -1, 1, 2]
        // neg = 3
        int neg = 0;

        while(neg < right.size() && right.get(neg) < 0) {
            neg++;
        }

        /*
         * NEGATIVE NUMBERS: Traverse from right to left.
         *
         * Example:
         * -3, -2, -1
         *
         * Traversal:
         * -1 -> -2 -> -3
         *
         * Squares:
         *  1 ->  4 ->  9
         *
         * Squares are now increasing, so we can move l forward.
         */
        int l = 0;

        for(int r = neg - 1; r >= 0; r--) {

            long x = right.get(r);
            long square = x * x;

            // Find the first left element strictly greater than square.
            // We use <= because the condition requires strictly greater.
            while(l < left.size() && left.get(l) <= square) {
                l++;
            }

            // All elements after index l satisfy the condition.
            count += left.size() - l;
        }

        /*
         * NON-NEGATIVE NUMBERS: Traverse from left to right.
         *
         * Squaring non-negative numbers preserves their order.
         *
         * Example:
         * right  = [1, 2, 3]
         * squares = [1, 4, 9]
         *
         * Therefore, we can traverse normally.
         *
         * Reset l because this is a separate traversal.
         * We cannot reuse the pointer position from negative numbers.
         */
        l = 0;

        for(int r = neg; r < right.size(); r++) {

            long x = right.get(r);
            long square = x * x;

            // Find the first left element strictly greater than square.
            while(l < left.size() && left.get(l) <= square) {
                l++;
            }

            // Count all valid elements remaining in left.
            count += left.size() - l;
        }

        return count;
    }
}
// Mistakes :
// 1. r++ instead of r--
// 2. for non pos numbers it starts from neg as neg elements are already done
// 3. we are comparing if left strictly greater than square of right, remember that
// 4. if we find one that meets 3, rest auto bigger as its sorted so just minus l from left