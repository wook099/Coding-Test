import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) return;
        int T = sc.nextInt(); // 테스트 케이스 수

        for (int tc = 1; tc <= T; tc++) {
            int N = sc.nextInt(); // 물건의 개수
            int W = sc.nextInt(); // 가방의 제한된 무게

            int[] weights = new int[N + 1]; // 물건의 무게들
            int[] profits = new int[N + 1]; // 물건의 가치들[cite: 1]

            // i=0은 0으로 그대로 둠.[cite: 1]
            for (int i = 1; i <= N; i++) {
                weights[i] = sc.nextInt();
                profits[i] = sc.nextInt();
            }

            int[][] D = new int[N + 1][W + 1]; // D[i][w] : 물건i까지 고려했을 경우의 w가방무게를 만족하는 최대가치!!![cite: 1]

            // 모든 아이템에 대해서 반복[cite: 1]
            for (int i = 1; i <= N; i++) {
                // 현 아이템의 1부터 목표무게 까지의 가치테이블을 만든다.[cite: 1]
                for (int w = 1; w <= W; w++) {
                    // 현 아이템의 무게가 가치테이블을 만들기 위한 무게보다 작거나 같다면[cite: 1]
                    // 선택 가능하며, 아래 둘중 최대 가치를 선택한다.[cite: 1]
                    // 1) 현 아이템을 선택하지 않았을 경우의 가치는 가치테이블에서 같은 무게의 이전아이템까지의 가치[cite: 1]
                    // 2) 현 아이템을 선택했을때의 가치와 가치테이블에서 해당 아이템의 무게만큼 뺀 무게의 이전아이템까지의 가치[cite: 1]
                    if (weights[i] <= w) {
                        D[i][w] = Math.max(D[i - 1][w], profits[i] + D[i - 1][w - weights[i]]);
                    } else { // 현 아이템의 무게가 가치테이블을 만들기 위한 무게보다 크다면 현 아이템 선택불가하므로[cite: 1]
                        // 최적의 가치는 가치테이블에서 같은 무게의 이전아이템까지의 가치[cite: 1]
                        D[i][w] = D[i - 1][w];
                    }
                }
            }

            System.out.println("#" + tc + " " + D[N][W]);
        }

        sc.close();
    }
}