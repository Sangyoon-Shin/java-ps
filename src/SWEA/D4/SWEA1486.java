package SWEA.D4;

import java.io.*;
import java.util.*;

public class SWEA1486 {
    static int t, n, b, min;
    static int[] h;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        t = Integer.parseInt(br.readLine());

        for (int tc = 1; tc <= t; tc++){
            st = new StringTokenizer(br.readLine());
            n = Integer.parseInt(st.nextToken());
            b = Integer.parseInt(st.nextToken());
            h = new int[n];

            st = new StringTokenizer(br.readLine());

            for (int i = 0; i < n; i++){
                h[i] = Integer.parseInt(st.nextToken());
            }

            min = Integer.MAX_VALUE;

            dfs(0, 0); // 현재 idx, 지금까지 합

            System.out.println("#" + tc + " " + (min - b));
        }
    }
    public static void dfs(int idx, int sum){
        if (idx == n){
            if (sum >= b){
                min = Math.min(sum, min);
            }
            return;
        }
        if (sum > min){
            return;
        }
        dfs(idx + 1, sum + h[idx]);
        dfs(idx + 1, sum);
    }
}
