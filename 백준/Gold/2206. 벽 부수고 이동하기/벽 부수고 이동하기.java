
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {

    static int N,M;
    static int[] dx ={1,-1,0,0};
    static int[] dy= {0,0,1,-1};
    static int[][] arr;
    static int[][][] dist;
    static int min=Integer.MAX_VALUE;
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        arr= new int[N+1][M+1];
        dist=new int[N+1][M+1][2];

        for (int i=1;i<=N;i++){
            String S = br.readLine();
            for (int j=1;j<=M;j++){
                arr[i][j]=S.charAt(j-1)-'0';
            }
        }

        dij(1,1);
        /*
        * 0은 이동 가능한 맵
        * 1은 벽 이동불가
        * 1,1 -> N,M으로 최단경로 이동 -> 다익스트라
        *
        * 1개의 벽을 부시고 이동 가능 -> 조합으로 처음에 벽하나 빼놓고 하기
        * 탐색중에 빼면 골치아픔 심지어 우선순위큐라 더 어려워짐
        * */
        if (min==Integer.MAX_VALUE)
            System.out.println(-1);
        else
            System.out.println(min);
    }

    static void dij(int x,int y){
        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= M; j++) {
                Arrays.fill(dist[i][j], Integer.MAX_VALUE);
            }
        }

        dist[1][1][0]=1;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->a[2]-b[2]);
        pq.add(new int[]{x,y,1,0});

        while (!pq.isEmpty()){

            int[] cur=pq.poll();
            int curX= cur[0];
            int curY= cur[1];
            int cost= cur[2];
            int broken = cur[3];

            if (curX == N && curY == M) {
                min = Math.min(min, cost);
                return;
            }

            for (int i=0;i<4;i++){
                int nx=curX+dx[i];
                int ny=curY+dy[i];

                if (nx<1||ny<1||nx>N||ny>M)
                    continue;

                if (arr[nx][ny]==0){
                    if (dist[nx][ny][broken]>cost+1){
                        dist[nx][ny][broken]=cost+1;
                        pq.add(new int[]{nx,ny,dist[nx][ny][broken],broken});
                    }
                }else {

                    if (broken == 0 &&dist[nx][ny][1]>cost+1){
                        dist[nx][ny][1]=cost+1;
                        pq.add(new int[]{nx,ny,dist[nx][ny][1],1});
                    }
                }


            }
        }
    }
}
