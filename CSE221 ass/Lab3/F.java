package Lab3;
import java.io.*;
import java.util.*;

public class F {
    static int idx = 0;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int size = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        Long[] arr = new Long[size];
        for(int i = 0; i < size; i++) {
            arr[i] = Long.parseLong(st.nextToken());
        }

        Long[] res = new Long[size];
        buildOrderBst(arr, 0, size - 1, res);
        for(long elem : res) {
            pw.print(elem + " ");
        }
        // if multiple test case, update idx to 0
        pw.flush();
    }
    public static void buildOrderBst(Long[] a, int l, int r, Long[] res) {
        if (l > r) return;

        int mid = l + (r - l) / 2;
        res[idx++] = a[mid]; // update root and advance
        buildOrderBst(a, l, mid - 1, res);
        buildOrderBst(a, mid + 1,  r, res);
    }
}
// Mistakes:
// 1. we are putting mid so mid - 1 and + 1