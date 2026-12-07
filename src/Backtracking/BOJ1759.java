package Backtracking;

import java.io.*;
import java.util.*;

public class BOJ1759 {
    static int l, c;
    static String[] words;
    static boolean[] v;
    static String s;
    static Set<String> set = new HashSet<>(List.of("a", "e", "i", "o", "u"));
    public static void main(String[] args) throws IOException{

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        l = Integer.parseInt(st.nextToken());
        c = Integer.parseInt(st.nextToken());

        words = new String[c];
        v = new boolean[c];
        s = "";

        st = new StringTokenizer(br.readLine());

        for (int i = 0; i < c; i++){
            words[i] = st.nextToken();
        }

        Arrays.sort(words);

        for (int i = 0; i < c; i++){
            int cnt = set.contains(words[i]) ? 0 : 1;
            if (cnt == 0){
                dfs(words[i], 1, 0);
            } else {
                dfs(words[i], 0, 1);
            }
        }
    }
    public static void dfs(String cur, int m, int j){
        if (cur.length() == l){
            if (m >= 1 && j >= 2){
                System.out.println(cur);
            }
            return;
        }

        // 중복 허용 x + 앞에서 나온 알파벳보다 지금 넣으려는 알파벳이 더 커야함
        // 최소 한개 모음 + 두개 자음 조건 놓침
        for (int i = 0; i < c; i++){
            if (!v[i] && !cur.isEmpty()){
                String front = String.valueOf(cur.charAt(cur.length() - 1));
                String next = words[i];
                if (front.compareTo(next) < 0){
                    v[i] = true;
                    cur += words[i];

                    // 백트래킹 할 때, 자/모음 개수도 갱신해줘야함?
                    int cnt = set.contains(words[i]) ? 0 : 1;
                    if (cnt == 0){
                        dfs(cur, m + 1, j);
                    } else {
                        dfs(cur, m, j + 1);
                    }

                    cur = cur.substring(0, cur.length() - 1);
                    v[i] = false;
                }
            }
        }
    }
}
