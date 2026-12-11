import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        String[] arr = new String[N];
        for (int i=0;i<N;i++){
            arr[i]=br.readLine();
        }

        int result=0;
        /*
        * 같은 단어가 연속으로는 괜찮은데 다시 또 나오면 안됨
        * 다 달라야 +1 아니면 0*/
        for (int i=0;i<N;i++){
            boolean flag=false;
            int[] visited= new int[26];

            visited[arr[i].charAt(0)-'a']++;//happy

            for (int j=0;j<arr[i].length()-1;j++){

                if (arr[i].charAt(j)-'a'!=arr[i].charAt(j+1)-'a'){//앞뒤 다를때
                    if (visited[arr[i].charAt(j+1)-'a']!=0){// 뒤에께 새삥이 아니면
                        flag=true;
                        break;
                    }
                    visited[arr[i].charAt(j + 1) - 'a']++;
                }
            }

            if (!flag)
                result++;

        }

        System.out.println(result);

    }
}
