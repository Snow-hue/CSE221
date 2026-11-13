import java.util.*; // MISTAKE: I dropped this once -> StringTokenizer wouldn't compile
import java.io.*;

public class G {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int r = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        // MISTAKE: was new int[r][c], but input is 1-indexed.
        // Coordinate (r, c) would go out of bounds, so add +1 padding.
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

        // MISTAKE: I had these swapped (i < mat[0].length, j < mat.length).
        // mat.length = rows, mat[0].length = cols. Only works by luck when r == c.
        for(int i = 0; i < mat.length; i++) {
           for(int j = 0; j < mat[0].length; j++) {
            if(mat[i][j] == 1) {
                // MISTAKE: k was only reset once (or never), so after knight #1
                // k was stuck at 8 and later knights got skipped (or crashed).
                // Each knight needs all 8 moves checked from k = 0.
                while(k < rows.length) {
                int newRow = i + rows[k];
                int newCol = j + cols[k];
                k++;
                // MISTAKE: newRow was compared to mat[0].length (cols).
                // Row checks use mat.length, col checks use mat[0].length.
                if(newRow >= 0 && newRow < mat.length && newCol >= 0 && newCol < mat[0].length) {
                    if(mat[newRow][newCol] == 1) {
                        bump = true;
                        break; // NOTE: only exits the while, not the for loops (still correct, just wasteful)
                    }
                }
              }
              k = 0; // THE FIX: reset k after each knight so the next one starts at move 0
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
