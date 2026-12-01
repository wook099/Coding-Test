
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    static int N,K;
    static int min = Integer.MAX_VALUE;
    static boolean[] visited = new boolean[100001];

    public static void main(String[] args) throws IOException {

        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st= new StringTokenizer(br.readLine());

        N=Integer.parseInt(st.nextToken());
        K=Integer.parseInt(st.nextToken());

        bfs(N);

        System.out.println(min);
    }
    static void bfs(int start){

        PriorityQueue<int[]> q = new PriorityQueue<>((a,b)->a[1]-b[1]);
        q.add(new int[]{start,0});

        while (!q.isEmpty()){

            int[] cur = q.poll();
            int pos=cur[0];
            int cost=cur[1];

            if (visited[pos])
                continue;

            if (K==pos){
                min=Math.min(min,cost);
                return;
            }
            visited[pos]=true;
            if (pos * 2 <= 100000 &&!visited[pos*2])
                q.add(new int[]{pos*2,cost});

            if (pos - 1 >= 0 &&!visited[pos-1])
                q.add(new int[]{pos-1,cost+1});

            if (pos + 1 <= 100000&&!visited[pos+1])
                q.add(new int[]{pos+1,cost+1});


        }


    }

}
