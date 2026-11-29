
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
    static int[] dx ={2,2,-2,-2,1,-1,1,-1};
    static int[] dy ={1,-1,1,-1,2,2,-2,-2};
    static int gX,gY,N;
    static int[][] arr;
    static boolean[][] visited;
    static int result=0;
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());

        for (int t=0;t<T;t++){
            N = Integer.parseInt(br.readLine());
            arr= new int[N][N];
            visited=new boolean[N][N];

            StringTokenizer st = new StringTokenizer(br.readLine());
            int x=Integer.parseInt(st.nextToken());
            int y=Integer.parseInt(st.nextToken());
            st= new StringTokenizer(br.readLine());
            gX=Integer.parseInt(st.nextToken());
            gY=Integer.parseInt(st.nextToken());

            bfs(x,y,0);

            System.out.println(result);
        }

    }
    static void bfs(int x,int y,int cnt){
        Queue<int[]> q = new ArrayDeque<>();
        q.add(new int[]{x,y,0});

        while (!q.isEmpty()){
            int[] cur= q.poll();
            int curX=cur[0];
            int curY=cur[1];
            int curCnt=cur[2];
            visited[curX][curY]=true;

            if (curX==gX&&curY==gY){
                result=curCnt;
                break;
            }

            for (int i=0;i<8;i++){
                int nx=curX+dx[i];
                int ny=curY+dy[i];

                if (nx<0||ny<0||nx>=N||ny>=N||visited[nx][ny])
                    continue;

                visited[nx][ny]=true;
                q.add(new int[]{nx,ny,curCnt+1});

            }
        }

    }
}
