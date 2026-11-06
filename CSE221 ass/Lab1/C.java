import java.io.*;
import java.util.*;

public class C {
    public static void main(String args[]) throws Exception{
     BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
     PrintWriter pw = new PrintWriter(System.out);
     int t = Integer.parseInt(br.readLine());

     while(t-- > 0) {
        long n = Integer.parseInt(br.readLine());
        long sum = 0;
        sum = (n * (n + 1))/2;
        pw.println(sum);
     }
     pw.flush();
    }
}
