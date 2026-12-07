package MST;

import java.io.*;
import java.util.*;

public class BOJ1197 {
    static int v, e;
    static int[] p;
    static int[][] info;
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        v = Integer.parseInt(st.nextToken());
        e = Integer.parseInt(st.nextToken());

        // 간선 비용 작은거부터 넣어줘야 하는데, 이때 사이클 형성 여부 판단해야함 -> 유니온 파인드
        p = new int[v + 1];
        for (int i = 1; i <= v; i++){
            p[i] = i;
        }

        info = new int[e][3];

        for (int i = 0; i < e; i++){
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int cost = Integer.parseInt(st.nextToken());
            info[i][0] = a; info[i][1] = b; info[i][2] = cost;
        }

        Arrays.sort(info, (a, b) -> {
           if (a[2] != b[2]) return Integer.compare(a[2], b[2]);
           return Integer.compare(a[0], b[0]);
        });

        int res = 0;
        for (int[] cur : info){
            int a = cur[0];
            int b = cur[1];
            int cost = cur[2];

            if (find(a) == find(b)) continue; // 이미 부모가 같으면 a, b 연결시 사이클 발생
            union(a, b);
            res += cost;
        }
        System.out.println(res);
    }
    public static int find(int x){

        if (p[x] == x){
            return x;
        }
        return p[x] = find(p[x]);
    }
    public static void union(int a, int b){

        int x = find(a);
        int y = find(b);

        if (x != y){
            p[y] = x;
        }
    }
}
