package Lab3;
import java.util.*;
import java.io.*;

public class H {
    static int preIdx = 0;
    static int fillIdx = 0;              //  pre[] from the end
    static int postIdx = 0;              
    static int size = 0;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        size = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        Long[] in = new Long[size];
        for (int i = 0; i < size; i++) {
            in[i] = Long.parseLong(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());
        Long[] post = new Long[size];
        for (int i = 0; i < size; i++) {
            post[i] = Long.parseLong(st.nextToken());
        }

        postIdx = size - 1;              
        fillIdx = size - 1;

        Long[] pre = new Long[size];
        preOrder(0, size - 1, in, post, pre);   

        for (long elem : pre) {
            pw.print(elem + " ");
        }
        pw.flush();
    }

    public static void preOrder(int inL, int inR, Long[] in, Long[] post, Long[] pre) {
        if (inL > inR) return;

        long root = post[postIdx--];     // root is LAST in postorder
        int mid = -1;

        for (int i = inL; i <= inR; i++) {
            if (root == in[i]) { mid = i; break; }
        }

        preOrder(mid + 1, inR, in, post, pre);   //  RIGHT first
        preOrder(inL, mid - 1, in, post, pre);   // then left

        pre[fillIdx--] = root;           // root last, fill backward
    }
}

// Mistake:
// 1. fill from back
// 2. right left root (opposite of post)





// 1. Consuming postorder (why right first)

// Postorder is left, right, root, so reading it backward gives root, right, left.
// After you grab the root, the next unread elements belong to the right subtree, so you must recurse right first.

// 2. Writing the answer (why fill from the end)

// You want the final array to look like [root][left subtree][right subtree].
// The right subtree is processed first, so it claims the last slots. The left subtree then claims the slots just before it, and the root is written last into the slot before those.
// Each subtree arranges itself the same way, so the whole array ends up in preorder.
// solve(inL, inR):
//     if inL > inR: return
//     root = post[p--]
//     m = position of root in inorder
//     solve(m+1, inR)      // right: takes the last slots
//     solve(inL, m-1)      // left: takes the slots before it
//     pre[f--] = root      // root goes in front of both