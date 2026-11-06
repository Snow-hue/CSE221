package Lab1;
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        int test = Integer.parseInt(br.readLine());
        for(int i = 0; i < test; i++) {
            int n = Integer.parseInt(br.readLine());
            if(n % 2 == 0) {
                pw.println(n + " is an Even number.");
            }
            else {
                pw.println(n+ " is an Odd number.");
            }
        }
        pw.close();
    }
}

