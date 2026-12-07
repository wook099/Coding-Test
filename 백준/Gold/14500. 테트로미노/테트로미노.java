
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    static int N,M;
    static int max=0;
    static int[][] arr;
    static int[] dx={1,-1,0,0};
    static int[] dy={0,0,1,-1};
    static boolean[][] visited;
    public static void main(String[] args) throws IOException {


        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N=Integer.parseInt(st.nextToken());
        M=Integer.parseInt(st.nextToken());

        arr=new int[N][M];
        visited=new boolean[N][M];

        for (int i=0;i<N;i++){
            st=new StringTokenizer(br.readLine());
            for (int j=0;j<M;j++){
                arr[i][j]=Integer.parseInt(st.nextToken());
            }
        }

        for (int i=0;i<N;i++){
            for (int j=0;j<M;j++){

                visited[i][j]=true;
                dfs(i,j,1,arr[i][j]);
                visited[i][j]=false;
                checkTShape(i,j);
            }
        }

        System.out.println(max);
    }
    static void dfs(int x,int y,int depth,int sum){

        if (depth==4){
            max=Math.max(max,sum);
            return;
        }

        for (int i=0;i<4;i++){
            int nx =x+dx[i];
            int ny= y+dy[i];

            if (nx<0||ny<0||nx>=N||ny>=M||visited[nx][ny])
                continue;

            visited[nx][ny]=true;
            dfs(nx,ny,depth+1,sum+arr[nx][ny]);
            visited[nx][ny]=false;
        }

    }

    static void checkTShape(int x,int y){ // 십자 구해서 하나 빼기
        int sum = arr[x][y];
        int minWing = Integer.MAX_VALUE;
        int cnt=0;

        for (int i = 0; i < 4; i++) {
            int nx = x + dx[i];
            int ny = y + dy[i];

            if (nx < 0 || ny < 0 || nx >= N || ny >= M)
                continue;

            cnt++;
            sum += arr[nx][ny];
            minWing = Math.min(minWing, arr[nx][ny]);// 4방향중 가장 작은 값을빼
        }

        if (cnt == 4) {
            max = Math.max(max, sum - minWing);
        } else if (cnt == 3) {
            max = Math.max(max, sum);
        }
    }
}
