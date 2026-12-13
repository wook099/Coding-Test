import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        int num=666;
        int cnt=1;
        while (cnt!=N){

            num++;
            int temp=num;
            
            while (temp>=666){
                if (temp%1000==666){
                    cnt++;
                    break;
                }
                temp/=10;
            }
        }
        System.out.println(num);
    }
}
