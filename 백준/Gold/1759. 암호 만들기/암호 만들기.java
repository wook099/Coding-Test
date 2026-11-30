
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {

    static int L,C;
    static char[] arr;
    static boolean[] selected;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        L = Integer.parseInt(st.nextToken());//4
        C = Integer.parseInt(st.nextToken());//6

        arr=new char[C];
        selected=new boolean[C];
        st=new StringTokenizer(br.readLine());

        for (int i=0;i<C;i++){
            arr[i]=st.nextToken().charAt(0);
        }
        Arrays.sort(arr);

        dfs(0,0);
    }

    static void dfs(int depth, int idx){

        if (depth==L){

            int cnt=0;
            for (int i=0;i<C;i++){

                if (selected[i]){
                    if (arr[i]=='a'||arr[i]=='e'||arr[i]=='i'||arr[i]=='o'||arr[i]=='u'){
                        cnt++;
                    }
                }
            }
            if (cnt>0&&cnt<L-1){
                for (int i=0;i<C;i++) {
                    if (selected[i]) {
                        System.out.print(arr[i]);
                    }
                }
                System.out.println();
            }


            return;
        }

        for (int i=idx;i<C;i++){

            if (selected[i])
                continue;

            selected[i]=true;
            dfs(depth+1,i+1);

            selected[i]=false;
        }

    }
}
