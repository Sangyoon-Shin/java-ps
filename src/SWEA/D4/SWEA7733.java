package SWEA.D4;

import java.io.*;
import java.util.*;

public class SWEA7733 {
    static int t, n, max, min ,res, cnt;
    static int[][] map;
    static boolean[][] visited;
    static int[] dr = new int[] {-1, 1, 0, 0};
    static int[] dc = new int[] {0, 0, -1, 1};
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        t = Integer.parseInt(br.readLine());

        for (int tc = 1; tc <= t; tc++){
            n = Integer.parseInt(br.readLine());
            map = new int[n][n];
            visited = new boolean[n][n];

            max = 0;
            min = 101;

            for (int i = 0; i < n; i++){
                st = new StringTokenizer(br.readLine());
                for (int j = 0; j < n; j++){
                    map[i][j] = Integer.parseInt(st.nextToken());
                    if (map[i][j] > max){
                        max = map[i][j];
                    }
                    if (map[i][j] < min){
                        min = map[i][j];
                    }
                }
            }

            res = 1;
            for (int i = min ; i <= max; i++){
                eat(i); // i번째 날짜에, 값이 i인 치즈 먹는거

                // visited = new boolean[n][n]; 처음엔 날짜마다 방문 배열 초기화함
                for (int idx = 0; idx < n; idx++){
                    Arrays.fill(visited[idx], false);
                }
                cnt = 0; // 치즈 먹고나서 먹지않은 덩어리 수
                for (int j = 0; j < n; j++){
                    for (int k = 0; k < n; k++){
                        if (map[j][k] > 0 && !visited[j][k]){
                            cnt++;
                            bfs(j, k);
                        }
                    }
                }
                res = Math.max(res, cnt);
            }

            System.out.println("#" + tc + " " + res);
        }
    }
    public static void eat(int day){
        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                if (map[i][j] == day){
                    map[i][j] = 0;
                }
            }
        }
    }
    public static void bfs(int r, int c){
        ArrayDeque<int[]> q = new ArrayDeque<>();

        visited[r][c] = true;
        q.addLast(new int[] {r, c});

        while (!q.isEmpty()){
            int[] cur = q.removeFirst();
            for (int i = 0; i < 4; i++){
                int ddr = cur[0] + dr[i];
                int ddc = cur[1] + dc[i];
                if (ddr < 0 || ddr >= n || ddc < 0 || ddc >= n){
                    continue;
                }
                if (map[ddr][ddc] > 0 && !visited[ddr][ddc]){
                    visited[ddr][ddc] = true;
                    q.addLast(new int[] {ddr, ddc});
                }
            }
        }

    }
}
