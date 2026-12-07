package SWEA.D2_D3;

import java.io.*;
import java.util.*;

public class SWEA1244 {
    static int t, cnt, res;
    static String val;
    static Set<String> set;
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        t = Integer.parseInt(br.readLine());

        for (int tc = 1; tc <= t; tc++){
            st = new StringTokenizer(br.readLine());
            val = st.nextToken();
            cnt = Integer.parseInt(st.nextToken());

            // 모든 경우의 수를 따지기
            // 가지치기 안하면 맨 마지막 케이스에서 터지네.
            // 만약에 count까지 갔을때 그 수가 최댓값이 아니라면? 그 값을 셋에 넣어서 다시 보지않도록 하기
            // 근데, 중요한건 count 3에서 1234랑, count 1에서 1234는 완전히 다르다는거지
            // count 1일때는 더 바꿔서 최댓값을 만들 수 있는 후보임
            char[] cur = val.toCharArray();
            res = 0;
            set = new HashSet<>();

            dfs(cur, 0);
            System.out.println("#" + tc + " " + res);
        }
    }
    public static void dfs(char[] arr, int count){
        String cur = count + " " + new String(arr);
        if (set.contains(cur)){
            return;
        }
        set.add(cur);

        if (count == cnt){
            int sum = 0;
            int pro = 1;
            for (int i = arr.length - 1; i >= 0; i--){
                sum += (arr[i] - '0') * pro;
                pro *= 10;
            }
            res = Math.max(res, sum);
            return;
        }
        for (int i = 0; i < arr.length -1 ; i++){
            for (int j = i + 1; j < arr.length; j++){
                swap(i, j, arr);
                dfs(arr, count + 1);
                swap(i, j, arr);
            }
        }
    }
    public static void swap(int x, int y, char[] arr){
        char tmp = arr[x];
        arr[x] = arr[y];
        arr[y] = tmp;
    }
}
