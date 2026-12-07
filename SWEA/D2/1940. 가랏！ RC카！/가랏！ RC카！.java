import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine().trim());

        for (int tc = 1; tc <= T; tc++) {
            int N = Integer.parseInt(br.readLine().trim());
            int speed = 0;
            int distance = 0;

            for (int i = 0; i < N; i++) {
                StringTokenizer st = new StringTokenizer(br.readLine());
                int cmd = Integer.parseInt(st.nextToken());

                if (cmd == 1) {
                    int accel = Integer.parseInt(st.nextToken());
                    speed += accel;
                } else if (cmd == 2) {
                    int decel = Integer.parseInt(st.nextToken());
                    speed = Math.max(0, speed - decel);
                }
                // cmd == 0일 때는 speed 변화 없음

                distance += speed;
            }

            sb.append('#').append(tc).append(' ').append(distance).append('\n');
        }

        System.out.print(sb);
    }
}