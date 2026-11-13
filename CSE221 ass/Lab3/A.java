package Lab3;
import java.io.*;
import java.util.*;

public class A {
    static long inv = 0;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int size = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int[] res = ms(arr);

        pw.println(inv);

        for (int elem : res) {
            pw.print(elem + " ");
        }

        pw.flush();
    }

    public static int[] ms(int[] arr) {
        int len = arr.length;
        if (len <= 1) {
            return arr;
        }
        int mid = len / 2;
        int[] left = ms(Arrays.copyOfRange(arr, 0, mid));
        int[] right = ms(Arrays.copyOfRange(arr, mid, len));

        return merge(left, right);
    }

    public static int[] merge(int[] l, int[] r) {
        int[] a = new int[l.length + r.length];
        int i = 0;
        int j = 0;
        int k = 0;

        while (i < l.length && j < r.length) {
            if (l[i] <= r[j]) {
                a[k] = l[i];
                i++;
            } else {
                a[k] = r[j];
                j++;
                inv += l.length - i;
            }
            k++;
        }

        while (i < l.length) {
            a[k] = l[i];
            i++;
            k++;
        }

        while (j < r.length) {
            a[k] = r[j];
            j++;
            k++;
        }
        return a;
    }
}

//Mistakes: in ms only take arr, l and r isnt required as we are using only len and mid