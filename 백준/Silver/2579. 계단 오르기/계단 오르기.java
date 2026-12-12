import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        //범위 보니까 dp여
        int N =Integer.parseInt(br.readLine());
        int[] arr =new int[N+1];
        for (int i=1;i<=N;i++){
            arr[i]=Integer.parseInt(br.readLine());
        }

        int[][] dp = new int[N+1][3];

        dp[1][1]=arr[1];

        for (int i=2;i<=N;i++){

            dp[i][1]=Math.max(dp[i-2][1],dp[i-2][2])+ arr[i];
            //1칸으로 오는 경우: 2칸전에 1인에가 뛰어올때,2인에가 뛰어올때
            dp[i][2]=dp[i-1][1]+arr[i];
            //2칸인에가 될때, 바로 이전에 1칸인애가 올라옴
        }

        System.out.println(Math.max(dp[N][1],dp[N][2]));
    }
}
