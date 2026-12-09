import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int m = Integer.parseInt(br.readLine().trim());
        int s = 0;

        while (m > 0) {
            m--;

            StringTokenizer st = new StringTokenizer(br.readLine());
            String op = st.nextToken();

            if (op.equals("all")) { s = (1 << 21) - 1; continue; }
            if (op.equals("empty")) { s = 0; continue; }

            int x = Integer.parseInt(st.nextToken());
            switch (op) {
                case "add":    s |= (1 << x); break;
                case "remove": s &= ~(1 << x); break;
                case "check":  bw.write((s & (1 << x)) != 0 ? "1\n" : "0\n"); break;
                case "toggle": s ^= (1 << x); break;
            }
        }
        bw.flush();
    }
}