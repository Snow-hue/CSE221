package Lab3;
import java.util.*;
import java.io.*;

public class prac {
    static int posIdx = 0;
    static int preIdx = 0;
    static int inIdx = 0;
    static int size = 0;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        size = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        long[] in = new long[size];
        for(int i = 0; i < size; i++) {
            in[i] = Long.parseLong(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());
        long[] post = new long[size];
        for(int i = 0; i < size; i++) {
            post[i] = Long.parseLong(st.nextToken());
        }
        posIdx = size - 1;
        long[] pre = new long[size];
        preIdx = size - 1;
        posOrder(in, pre, post, 0, size - 1);
        for(long elem : pre) {
            pw.print(elem + " ");
        }
        
        pw.close();
    }
    public static void posOrder(long[] in, long[] pre, long[] post, int inL, int inR) {
        
        if(inL > inR) {
            return;
        }
        long root = post[posIdx--];
        int mid = -1;

        for(int i = inL; i <= inR; i++) {
            if(root == in[i]) {
                mid = i;
                break;
            }
        }
      
         posOrder(in, pre, post, mid + 1, inR);
       posOrder(in, pre, post, inL, mid - 1);
      
      pre[preIdx--] = root;

    }
}