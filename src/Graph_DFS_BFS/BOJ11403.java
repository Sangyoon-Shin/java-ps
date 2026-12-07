package Graph_DFS_BFS;

import java.io.*;
import java.util.*;

public class BOJ11403 {
    static int n;
    static int[][] map;
    static ArrayList<Integer>[] g;
    static boolean[] v;
    public static void main(String[] args) throws IOException{

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        n = Integer.parseInt(br.readLine());
        map = new int[n][n];
        g = new ArrayList[n];

        for (int i = 0; i < n; i++){
            g[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++){
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < n; j++){
                // i -> j 로의 경로가 있는 것
                if (Integer.parseInt(st.nextToken()) > 0){
                    g[i].add(j);
                }
            }
        }

        // 앞에서부터 bfs 돌리면서 연결된 각 정점들의 관계 업데이트 해주기
        for (int i = 0; i < n; i++){
            v = new boolean[n];
            bfs(i);
        }

        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                System.out.print(map[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void bfs(int start){
        ArrayDeque<Integer> q = new ArrayDeque<>();
        v[start] = true;
        q.offerLast(start);

        while (!q.isEmpty()){
            int cur = q.pollFirst();
            for (int next : g[cur]){
                if (next == start){
                    map[start][start] = 1;
                    continue;
                }
                if (!v[next]){
                    map[start][next] = 1;
                    v[next] = true;
                    q.offerLast(next);
                }
            }
        }
    }
}
