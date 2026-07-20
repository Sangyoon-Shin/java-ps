package SWEA.D4;

import java.io.*;
import java.util.*;


public class SWEA7465 {
    static int t, n, m;
    static ArrayList<Integer>[] graph;
    static int res;
    static boolean[] visited;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        t = Integer.parseInt(br.readLine());
        for (int tc = 1; tc <= t; tc++){
            st = new StringTokenizer(br.readLine());
            n = Integer.parseInt(st.nextToken());
            m = Integer.parseInt(st.nextToken());

            graph = new ArrayList[n + 1];
            for (int i = 0; i <= n; i ++){
                graph[i] = new ArrayList<>();
            }

            for (int i = 0; i < m; i++){
                st = new StringTokenizer(br.readLine());
                int v = Integer.parseInt(st.nextToken());
                int w = Integer.parseInt(st.nextToken());

                graph[v].add(w);
                graph[w].add(v);
            }

            visited = new boolean[n + 1];
            res = 0;
            for (int i = 1; i <= n; i++){
                if (!visited[i]){
                    res++;
                    bfs(i);
                }
            }
            System.out.println("#" + tc + " " + res);
        }
    }
    public static void bfs(int start){
        ArrayDeque<Integer> q = new ArrayDeque<>();

        visited[start] = true;
        q.addLast(start);

        while (!q.isEmpty()){
            int cur = q.removeFirst();
            for (int next : graph[cur]){
                if (!visited[next]){
                    visited[next] = true;
                    q.addLast(next);
                }
            }
        }
    }
}
