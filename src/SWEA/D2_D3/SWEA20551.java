package SWEA.D2_D3;

import java.io.*;
import java.util.*;

public class SWEA20551 {
    static int t;
    static int[] candy;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        t = Integer.parseInt(br.readLine());
        for (int tc = 1; tc <= t; tc++){
            candy = new int[3];
            st = new StringTokenizer(br.readLine());

            for (int i = 0; i < 3; i++){
                candy[i] = Integer.parseInt(st.nextToken());
            }

            int cnt = 0;
            boolean isPossible = true;
            for (int i = 2; i > 0; i--){
                while (candy[i] <= candy[i - 1]){
                    candy[i - 1]--;
                    cnt++;
                }
                if (candy[i - 1] < 1){
                    isPossible = false;
                    break;
                }
            }
            if (isPossible){
                System.out.println("#" + tc + " " + cnt);
            } else {
                System.out.println("#" + tc + " -1");
            }
        }
    }
}
