package Lab3;
import java.util.*;
import java.io.*;

public class G {
    static int postIdx = 0;
    static int preIdx = 0;
       public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int size = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        Long[] in = new Long[size];
        for(int i = 0; i < size; i++) {
            in[i] = Long.parseLong(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());
        Long[] pre = new Long[size];
        for(int i = 0; i < size; i++) {
            pre[i] = Long.parseLong(st.nextToken());
        }

        Long[] post = new Long[size];
        posOrder(0, size - 1, in, pre, post);

        for(long elem : post) {
            pw.print(elem + " ");
        }
        
        pw.flush();
    }
    public static void posOrder(int inL, int inR, Long[] in, Long[] pre, Long[] post) {
        if(inL > inR) return;
        long root = pre[preIdx++];
        int mid = -1; // index of root in inorder

        for(int i = inL; i <= inR; i++) {
            if(root == in[i]) {
                mid = i;
                break;
            }
        }
        posOrder(inL, mid - 1, in, pre, post); // left subtree
        posOrder(mid + 1, inR, in, pre, post); // right subtree

        post[postIdx++] = root;
    }
}
// mistake: write condition first