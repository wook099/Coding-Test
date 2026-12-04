
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {


        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int[][] arr = new int[n+1][n+1];


        for (int i=0;i<m;i++){

            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            arr[a][b]=1;// a<b 라는 뜻
        }

        for (int k=1;k<=n;k++){
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= n; j++) {
                    if (arr[i][k]==1&&arr[k][j]==1)
                        arr[i][j]=1;
                }
            }
        }

        //잉제 확인 내가 몇번쨰인지 알면 cnt++

        int result=0;

        for (int i=1;i<=n;i++){
            int cnt=0;
            for (int j=1;j<=n;j++){
                if (arr[i][j]==1 || arr[j][i]==1)
                    cnt++;
            }
            if (cnt==n-1)
                result++;

        }


        System.out.println(result);


        /*
        * 1~N의 학생들이 있음 키는 모두 다름
        *
        * a < b로 M번 비교
        * */
    }
}
