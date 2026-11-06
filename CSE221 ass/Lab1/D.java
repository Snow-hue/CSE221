import java.io.*;
import java.util.*;

public class D {
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            PrintWriter pw = new PrintWriter(System.out);
            int t = Integer.parseInt(br.readLine());

            while(t-- > 0) {
                int size = Integer.parseInt(br.readLine());
                int[] arr = new int[size];
                StringTokenizer st = new StringTokenizer(br.readLine());
                boolean sorted = true;
                for(int i = 0; i < size; i++) {
                    arr[i] = Integer.parseInt(st.nextToken());
                }
                for(int i = size - 1; i > 0; i--) {
                    if(i != 0) {
                        if(!(arr[i] >= arr[i-1])) {
                            sorted = false;
                            break;
                        }
                    }
                }
                if(sorted) {
                    pw.println("YES");
                }
                else {
                    pw.println("NO");
                }
            }
            pw.close();
        }
    }
