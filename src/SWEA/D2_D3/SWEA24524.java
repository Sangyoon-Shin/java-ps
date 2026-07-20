package SWEA.D2_D3;

import java.io.*;
import java.util.*;

public class SWEA24524 {
    static int t, n;
    static int[] arr;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        t = Integer.parseInt(br.readLine());
        for (int tc = 1; tc <= t; tc++){
            n = Integer.parseInt(br.readLine());
            arr = new int[n];

            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++){
                arr[i] = Integer.parseInt(st.nextToken());
            }

            // 하나씩 제외하고 거리재기
            int res = Integer.MAX_VALUE;
            for (int i = 1; i < n - 1; i++){
                ArrayList<Integer> newArr = new ArrayList<>();
                for (int j = 0; j < n; j++){
                    if (i != j){
                        newArr.add(arr[j]);
                    }
                }

                int sum = 0;
                for (int j = 0; j < n - 2; j++){
                    sum += Math.abs(newArr.get(j) - newArr.get(j + 1));
                }
                res = Math.min(res, sum);
            }
            System.out.println(res);
        }
    }
}
