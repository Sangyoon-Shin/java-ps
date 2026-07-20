package SWEA.D4;

import java.io.*;
import java.util.*;

public class SWEA3752 {
    static int t, n;
    static int[] num;
    static Set<Integer> set;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        t = Integer.parseInt(br.readLine());
        for (int tc = 1; tc <= t; tc++){
            n = Integer.parseInt(br.readLine());
            num = new int[n];

            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++){
                num[i] = Integer.parseInt(st.nextToken());
            }

            

            System.out.println("#" + tc + " " + set.size());
        }
    }
}
