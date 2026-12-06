
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static int[] dx ={1,-1,0,0};
    static int[] dy= {0,0,1,-1};
    static int M,N,K;
    static boolean[][] arr;
    static int cnt=0;
    static List<Integer> list=new ArrayList<>();

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        M =Integer.parseInt(st.nextToken());
        N =Integer.parseInt(st.nextToken());
        K =Integer.parseInt(st.nextToken());


        arr= new boolean[N][M];
        for (int i=0;i<K;i++) {
            st = new StringTokenizer(br.readLine());
            int x1 = Integer.parseInt(st.nextToken());
            int y1 = Integer.parseInt(st.nextToken());
            int x2 = Integer.parseInt(st.nextToken());
            int y2 = Integer.parseInt(st.nextToken());

            for (int x=x1;x<x2;x++){
                for (int y=y1;y<y2;y++){
                    arr[x][y]=true;
                }
            }
        }

        for (int i=0;i<N;i++){
            for (int j=0;j<M;j++){
                if (!arr[i][j]){
                    cnt++;
                    arr[i][j]=true;
                    bfs(i,j);
                }
            }
        }
        System.out.println(cnt);

        int[] result=new int[list.size()];

        for (int i=0;i< list.size();i++){
            result[i]= list.get(i);
        }
        Arrays.sort(result);
        for (int i=0;i< list.size();i++){
            System.out.print(result[i]+" ");
        }

    }
    static void bfs(int x,int y){

        Queue<int[]> q= new ArrayDeque<>();
        q.add(new int[]{x,y});
        int listcost=0;
        int area=1;
        while (!q.isEmpty()){
            int[] cur= q.poll();
            int curX=cur[0];
            int curY=cur[1];

            for (int i=0;i<4;i++){
                int nx= curX+dx[i];
                int ny= curY+dy[i];

                if (nx<0||ny<0||nx>=N||ny>=M||arr[nx][ny])
                    continue;

                arr[nx][ny]=true;
                area++;
                q.add(new int[]{nx,ny});
            }
        }
        list.add(area);

    }
}
