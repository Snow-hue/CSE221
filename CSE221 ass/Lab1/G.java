import java.io.*;
import java.util.*;

public class G {
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int test = Integer.parseInt(br.readLine());

        while(test-- > 0) {
            int n = Integer.parseInt(br.readLine());
            ArrayList<Integer> ID = new ArrayList<>();
            ArrayList<Integer> marks = new ArrayList<>();
            StringTokenizer st1 = new StringTokenizer(br.readLine());
            StringTokenizer st2 = new StringTokenizer(br.readLine());

            for(int i = 0; i < n; i++) {
                  ID.add(Integer.parseInt(st1.nextToken()));
            }
            for(int i = 0; i < n; i++) {
                  marks.add(Integer.parseInt(st2.nextToken()));
            }
            int moves = 0;
             for(int i = 0; i < n - 1; i++) {
                int maxIdx = i;
                for(int j = i + 1; j < n; j++) {
                 if(marks.get(j) > marks.get(maxIdx) || (marks.get(j).equals(marks.get(maxIdx)) && ID.get(j) < ID.get(maxIdx))) {
                    maxIdx = j;                         
                 }
                }
                if(maxIdx != i) {                     
                    int temp1 = marks.get(i);
                    marks.set(i, marks.get(maxIdx));
                    marks.set(maxIdx, temp1);
                    int temp2 = ID.get(i);
                    ID.set(i, ID.get(maxIdx));
                    ID.set(maxIdx, temp2);
                    moves++;
                }
            }
            
            pw.println("Minimum swaps: " +moves);
            StringBuilder s = new StringBuilder();
            for(int i = 0; i < n; i++) {
               s.append("ID: " + ID.get(i) + " Mark: " + marks.get(i)).append('\n');
            }
            pw.print(s);
        }
            pw.flush();
    }
}

// With arrays - from ai
// import java.io.*;
// import java.util.*;

// public class G {
//     public static void main(String args[]) throws Exception {
//         BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//         PrintWriter pw = new PrintWriter(System.out);
//         int test = Integer.parseInt(br.readLine());

//         while(test-- > 0) {
//             int n = Integer.parseInt(br.readLine());
//             int[] ID = new int[n];
//             int[] marks = new int[n];
//             StringTokenizer st1 = new StringTokenizer(br.readLine());
//             StringTokenizer st2 = new StringTokenizer(br.readLine());

//             for(int i = 0; i < n; i++) {
//                 ID[i] = Integer.parseInt(st1.nextToken());
//             }
//             for(int i = 0; i < n; i++) {
//                 marks[i] = Integer.parseInt(st2.nextToken());
//             }

//             int moves = 0;
//             for(int i = 0; i < n - 1; i++) {
//                 int maxIdx = i;
//                 for(int j = i + 1; j < n; j++) {
//                     if(marks[j] > marks[maxIdx] || (marks[j] == marks[maxIdx] && ID[j] < ID[maxIdx])) {
//                         maxIdx = j;
//                     }
//                 }
//                 if(maxIdx != i) {
//                     int temp1 = marks[i];
//                     marks[i] = marks[maxIdx];
//                     marks[maxIdx] = temp1;
//                     int temp2 = ID[i];
//                     ID[i] = ID[maxIdx];
//                     ID[maxIdx] = temp2;
//                     moves++;
//                 }
//             }

//             pw.println("Minimum swaps: " + moves);
//             StringBuilder s = new StringBuilder();
//             for(int i = 0; i < n; i++) {
//                 s.append("ID: " + ID[i] + " Mark: " + marks[i]).append('\n');
//             }
//             pw.print(s);   // print, not println, to avoid the blank line
//         }
//         pw.flush();
//     }
// }


// swapping using collections -> Collections.swap(list, i, j) [for arraylist]

