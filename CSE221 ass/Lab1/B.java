import java.io.*;
import java.util.*;

public class B {
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int t = Integer.parseInt(br.readLine());

        while(t-- > 0) {
            StringTokenizer s = new StringTokenizer(br.readLine());
            long n1 = 0;
            long n2 = 0;
            String op = "";

            for(int i = 0; i < 4; i++) {
                if(i == 0) {
                    s.nextToken();
                }
                else if(i == 1) {
                  n1 = Long.parseLong(s.nextToken());
                }
                else if(i == 2) {
                    op = s.nextToken();
                }
                else if(i == 3) {
                    n2 = Long.parseLong(s.nextToken());
                }
            }
            if(op.equals("+")) {
                    pw.println(n1 + n2);
                }
                else if(op.equals("-")) {
                    pw.println(n1 - n2);
                }
                else if(op.equals("/")) {
                    double value = (double)n1 / n2;
                    pw.println(String.format("%.10f", value));
                }
                else if(op.equals("%")) {
                    pw.println(n1 % n2);
                }
                else if(op.equals("&")) {
                    pw.println(n1 & n2);
                }
                else if(op.equals("|")) {
                    pw.println(n1 | n2);
                }
                else if(op.equals("^")) {
                    pw.println(n1 ^ n2);
                }
                else if(op.equals("<<")) {
                    pw.println(n1 << n2);
                }
                else if(op.equals(">>")) {
                    pw.println(n1 >> n2);
                }
                else if(op.equals("*")) {
                    pw.println(n1 * n2);
                }
        }
        pw.flush();
    }
}