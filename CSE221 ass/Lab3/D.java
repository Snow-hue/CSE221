package Lab3;
import java.io.*;
import java.util.*;

public class D {
    static final long mod = 1000000007L;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int test = Integer.parseInt(br.readLine());

        while(test-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            ArrayList<Long> A = new ArrayList<>();
            for(long i = 0; i < 4; i++) {
                A.add(Long.parseLong(st.nextToken()));
            }
            st = new StringTokenizer(br.readLine());
            long X = Long.parseLong(st.nextToken());

            ArrayList<Long> result = fastMat(A, X);
            pw.println(result.get(0) + " " + result.get(1));
            pw.println(result.get(2) + " " + result.get(3));
        }
        pw.flush();
    }
    public static ArrayList<Long> fastMat(ArrayList<Long> A, long X) {
    ArrayList<Long> result = new ArrayList<>(Arrays.asList(1L, 0L, 0L, 1L));
       while(X > 0) {
        if(X % 2 != 0) {
          result = multiply(result, A);
        }
       
       A = multiply(A, A);
       X /= 2;
    }
    return result;
  }
  public static ArrayList<Long> multiply(ArrayList<Long> a, ArrayList<Long> b) {
    long a00 = a.get(0), a01 = a.get(1), a10 = a.get(2), a11 = a.get(3);
    long b00 = b.get(0), b01 = b.get(1), b10 = b.get(2), b11 = b.get(3);

    ArrayList<Long> mat = new ArrayList<>();
    mat.add((a00 * b00 + a01 * b10) % mod); // mat00
    mat.add((a00 * b01 + a01 * b11) % mod); // mat01
    mat.add((a10 * b00 + a11 * b10) % mod); // mat10
    mat.add((a10 * b01 + a11 * b11) % mod); // mat11

    return mat;
  }
}
