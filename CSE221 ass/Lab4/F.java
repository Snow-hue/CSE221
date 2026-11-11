import java.io.*;
import java.util.*;

public class F {
  public static void main(String[] args) throws Exception {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int n = Integer.parseInt(br.readLine().trim());
    StringTokenizer st = new StringTokenizer(br.readLine());
    int i = Integer.parseInt(st.nextToken());
    int j = Integer.parseInt(st.nextToken());

    int[] row = {-1, -1, -1, 0, 0, 1, 1, 1};
    int[] col = {-1, 0, 1, -1, 1, -1, 0, 1};

    ArrayList<Integer> arr = new ArrayList<>();
    int count = 0;

    for (int idx = 0; idx < 8; idx++) {
      int newRow = i + row[idx];
      int newCol = j + col[idx];
      if (newRow >= 1 && newRow <= n && newCol >= 1 && newCol <= n) {
        arr.add(newRow);
        arr.add(newCol);
        count++;
      }
    }

    StringBuilder sb = new StringBuilder();
    sb.append(count).append("\n");
    for (int k = 0; k < arr.size(); k += 2) {
      sb.append(arr.get(k)).append(" ").append(arr.get(k + 1)).append("\n");
    }
    System.out.print(sb);
  }
}