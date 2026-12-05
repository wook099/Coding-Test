import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st =new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int S = Integer.parseInt(st.nextToken());

        int[] arr = new int[N];
        st =new StringTokenizer(br.readLine());
        for (int i=0;i<N;i++){
            arr[i]=Integer.parseInt(st.nextToken());
        }


        //투포인터는 둘다 0에서 출발함
        //right먼저 출발해서 값을 찾으면 left를 앞당겨서 최소 길이를 구함
        int left=0;
        int right=0;
        int min=Integer.MAX_VALUE;
        int sum=0;
        boolean flag=false;
        while (true){

            if (sum>=S){// 조건 만족 최단거리 구하기
                min=Math.min(min,right-left);//
                sum-=arr[left];//만족했으니 left를 뺴보기
                left++;

            }else if(right==N){// N이 끝까지 영역확장했는데 조건 만족못했을때 나가기
                break;
            }else {// 못해서 영역확장
                sum+=arr[right];
                right++;
            }
        }
        /*
        * 조건을 뻈는데도 만족하면 left를 뺴보고 , 빼보니 만족이 안되면 오른쪽을 끝까지 늘려*/

        if (min==Integer.MAX_VALUE){
            System.out.println("0");
        }else {
            System.out.println(min);
        }
        /*
        * N (10 ≤ N < 100,000)과 S (0 < S ≤ 100,000,000)
        * dfs,bfs 완탐자체가 안됨. 이중포문도 바로터져서 안됨
        * */

    }
}
