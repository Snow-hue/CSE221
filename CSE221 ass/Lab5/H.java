package Lab5;
import java.util.*;
import java.io.*;

public class H {
    // Directions: Up, Down, Left, Right
    static int[] dr = {-1, 1, 0, 0}; // helps up down
    static int[] dc = {0, 0, -1, 1}; // helps left right

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());

        int r = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());

        // 1. Build the 2D ArrayList
        ArrayList<ArrayList<Character>> graph = new ArrayList<>();
        for (int i = 0; i < r; i++) {
            graph.add(new ArrayList<>());
            String line = br.readLine().trim();
            for (int j = 0; j < c; j++) {
                graph.get(i).add(line.charAt(j));
            }
        }

        // 2. Scan the entire grid and launch BFS on unvisited target cells
        boolean[][] visited = new boolean[r][c];
        char target = 'D'; 
        int max = 0;

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (graph.get(i).get(j) != '#' && !visited[i][j]) { //start from any non-wall cell
                    int curCount = bfs(graph, visited, i, j, r, c, target);
                    max = Math.max(max, curCount);
                }
            }
        }

        pw.println(max); 
        pw.close();
    }

    public static int bfs(ArrayList<ArrayList<Character>> graph, boolean[][] visited,
           int startR, int startC, int r, int c, char target) {
        Queue<int[]> queue = new ArrayDeque<>();
        queue.add(new int[]{startR, startC});
        visited[startR][startC] = true; 

        int count = 0;

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int currR = curr[0];
            int currC = curr[1];
            if (graph.get(currR).get(currC) == target) count++; // d count

            // Check all 4 neighbors
            for (int d = 0; d < 4; d++) {
                int nextR = currR + dr[d];   // up/down changes the row
                int nextC = currC + dc[d];   // left/right changes the column
                
                if (nextR >= 0 && nextR < r && nextC >= 0 && nextC < c) {
                    //walk through any non-obs cell
                    if (!visited[nextR][nextC] && graph.get(nextR).get(nextC) != '#') { 
                        visited[nextR][nextC] = true;
                        queue.add(new int[]{nextR, nextC});
                    }
                }
            }
        }

        return count;
    }
}