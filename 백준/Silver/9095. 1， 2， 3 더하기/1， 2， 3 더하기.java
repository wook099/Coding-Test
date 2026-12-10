
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    static int N,M;
    static int cnt=0;
    static int sum=0;
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine());

        for (int i=0;i<N;i++){
            cnt=0;
            M=Integer.parseInt(br.readLine());
            dfs(0);
        /*
        순열
        * */
            System.out.println(cnt);
        }


    }
    static void dfs(int sum){

        if (sum==M){
            cnt++;
            return;
        }
        if (sum>M)
            return;

        for (int i=1;i<=3;i++){

            sum+=i;
            dfs(sum);
            sum-=i;
        }
    }
}
