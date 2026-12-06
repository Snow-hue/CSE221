package Lab6;
import java.util.*;
import java.io.*;

public class F {
    public static void main(String[] args) throws Exception {
       BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
       PrintWriter pw = new PrintWriter(System.out);
       int n = Integer.parseInt(br.readLine().trim());

       String[] words = new String[n];
       boolean[] seen = new boolean[26];

       for (int i = 0; i < n; i++) {
       words[i] = br.readLine().trim();
       for (int j = 0; j < words[i].length(); j++) {
           seen[words[i].charAt(j) - 'a'] = true;
        }
       }

       // build edges from adjacent word pairs
       boolean[][] edge = new boolean[26][26];
       int[] indeg = new int[26];

       StringBuilder sb = new StringBuilder();

       for(int i = 0; i < n - 1; i++) {
        String a = words[i];
        String b = words[i + 1];

        int len = Math.min(a.length(), b.length());
        int k = 0;

        while(k < len && a.charAt(k) == b.charAt(k)) k++; // k stops at first diff or shorter length of words

        if(k == len) { // no different char was found
            if(a.length() > b.length()) {
                pw.println(-1); // prefix length cant be longer
                pw.close();
                return;
            }
        }
        else {
            int u = a.charAt(k) - 'a';
            int v = b.charAt(k) - 'a';

            if(!edge[u][v]) { // if not already checked
                edge[u][v] = true;
                indeg[v]++; // incoming ++ (u->v)
            }            
        }
       } // for loop ends here

        PriorityQueue<Integer> q = new PriorityQueue<>(); // min heap -> smol comes first
        int total = 0; // counts distincts letters
        for(int c = 0; c < 26; c++) {
            if(seen[c]) { // seen true means it exist in my input
                total++;
                if(indeg[c] == 0) q.offer(c);
            }
        }

        // kahns algo
        while(!q.isEmpty()) {
            int curr = q.poll(); // remove smallest element
            sb.append((char) (curr + 'a'));

            for(int c = 0; c < 26; c++) {
                if(edge[curr][c]) {
                    indeg[c]--;
                    if(indeg[c] == 0) q.offer(c);
                }
            }
        }

        if(sb.length() < total) { // if less, indeg didnt reach 0, cycle exists 
            pw.println(-1);
        }
        else {
            pw.println(sb);
        }

        pw.close();
    }
}