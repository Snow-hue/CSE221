package Lab5;
import java.util.*;
import java.io.*;

public class prac {
    public static boolean[][] visited;
    public static int[] posR = {-1, 1, 0, 0};
    public static int[] posC = {0, 0, -1, 1};
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int row = Integer.parseInt(st.nextToken());
        int col = Integer.parseInt(st.nextToken());

        ArrayList<ArrayList<Character>> graph = new ArrayList<>();

        for(int r = 0; r < row; r++) {
             graph.add(new ArrayList<>());
             String line = br.readLine();
             for(int c = 0; c < col; c++) {
                graph.get(r).add(line.charAt(c));
             }
        }

        char target = 'D';
        visited = new boolean[row + 1][col + 1];
        int max = Integer.MIN_VALUE;

        for(int i = 0; i < row; i++) {
            for(int j = 0; j < col; j++) {
                if(!visited[i][j] && graph.get(i).get(j) != '#') {
                    int curCount = bfs(graph, i, j, row, col, target);
                    max = Math.max(curCount, max);
                }
            }
        }

        pw.println(max);
        pw.close();
    }
    public static int bfs(ArrayList<ArrayList<Character>> graph, int nr, int nc, int row, int col, char target) {
        int count = 0;
        Queue<int[]> q = new ArrayDeque<>();
        q.add(new int[]{nr, nc});
        visited[nr][nc] = true;

        while(!q.isEmpty()) {
            int[] curr = q.poll();
            int currR = curr[0];
            int currC = curr[1];
            if(graph.get(currR).get(currC) == target) count++;

            for(int d = 0; d < 4; d++) {
               int nextR = currR + posR[d];
               int nextC = currC + posC[d];

               if(nextR >= 0 && nextR < row && nextC >= 0 && nextC < col && !visited[nextR][nextC]
                && graph.get(nextR).get(nextC) != '#') {
                  visited[nextR][nextC] = true;
                  q.add(new int[] {nextR, nextC});
               }
            }
        }

        return count;
    }
}