import java.util.*;
import java.io.*;

public class G {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int r = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        int[][] mat = new int[r + 1][c + 1];
        while(K-- > 0) {
            st = new StringTokenizer(br.readLine());
            int ro = Integer.parseInt(st.nextToken());
            int co = Integer.parseInt(st.nextToken());
            mat[ro][co] = 1;
        }
        
        int[] rows = {-1, 1, -1, 1, -2, -2, 2, 2};
        int[] cols = {-2, -2, 2, 2, -1, 1, -1, 1};
        int k = 0;
        boolean bump = false;

        for(int i = 0; i < mat.length; i++) {
           for(int j = 0; j < mat[0].length; j++) {
            if(mat[i][j] == 1) {
                while(k < rows.length) {
                int newRow = i + rows[k];
                int newCol = j + cols[k];
                k++;
                if(newRow >= 0 && newRow < mat.length && newCol >= 0 && newCol < mat[0].length) {
                    if(mat[newRow][newCol] == 1) {
                        bump = true;
                        break;
                    }
                }
                }
            }
           }
        }
    
        if(bump) {
            pw.println("YES");
        }
        else {
            pw.println("NO");
        }
        pw.close();
    }
}
