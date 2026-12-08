import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        while (true) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int[] s = new int[3];
            for (int i = 0; i < 3; i++) {
                s[i] = Integer.parseInt(st.nextToken());
            }

            if (s[0] == 0 && s[1] == 0 && s[2] == 0) break;

            Arrays.sort(s);

            if (s[0] * s[0] + s[1] * s[1] == s[2] * s[2]) {
                sb.append("right\n");
            } else {
                sb.append("wrong\n");
            }
        }

        System.out.print(sb);
    }
}