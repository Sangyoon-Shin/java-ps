import java.io.*;
import java.util.*;

public class Main{
    public static int t, n;
    public static int[][] map;
    public static boolean[][] visited;
    public static int[] dr = new int[] {-1, 1, 0, 0, -1, -1, 1, 1};
    public static int[] dc = new int[] {0, 0, -1, 1, -1, 1, -1, 1};
    public static ArrayDeque<int[]> q;
    public static int res;
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        t = Integer.parseInt(br.readLine());
        for (int tc = 1; tc <= t; tc++){
            n = Integer.parseInt(br.readLine());

            map = new int[n][n];
            visited = new boolean[n][n];

            for (int i = 0; i < n; i++){
                String s = br.readLine();
                for (int j = 0; j < n; j++){
                    if (s.charAt(j) == '.'){
                        map[i][j] = 0;
                    } else {
                        map[i][j] = -1;
                    }
                }
            }

            // 일단 지뢰없는 곳에서 각 위치에서의 주변 지뢰 갯수 찾기 -> 주변에 지뢰가 하나도 없는 부분들에서 bfs 실행해야함.

            for (int i = 0; i < n; i++){
                for (int j = 0; j < n; j++){
                    if (map[i][j] == 0){
                        countBomb(i, j);
                    }
                }
            }

            res = 0;

            // 0인 지점들을 한 번에 넣어두고 돌리면 중복으로 세는거 생기네
            for (int i = 0; i < n; i++){
                for (int j = 0; j < n; j++){
                    if (map[i][j] == 0 && !visited[i][j]){
                        res++;
                        bfs(i, j);
                    }
                }
            }

            for (int i = 0; i < n; i++){
                for (int j = 0; j < n; j++){
                    if (map[i][j] > 0 && !visited[i][j]){
                        res++;
                    }
                }
            }
            System.out.println("#" + tc + " " + res);
        }
    }
    public static void countBomb(int r, int c){
        int cnt = 0;
        for (int i = 0; i < 8; i++){
            int ddr = r + dr[i];
            int ddc = c + dc[i];
            if (ddr >= 0 && ddr < n && ddc >= 0 && ddc < n){
                if (map[ddr][ddc] == -1){
                    cnt++;
                }
            }
        }
        map[r][c] = cnt;
    }
    public static void bfs(int r, int c){

        q = new ArrayDeque<>();
        visited[r][c] = true;
        q.addLast(new int[] {r, c});

        while (!q.isEmpty()){
            int[] cur = q.removeFirst();
            for (int i = 0; i < 8; i++){
                int ddr = cur[0] + dr[i];
                int ddc = cur[1] + dc[i];
                if (ddr >= 0 && ddr < n && ddc >= 0 && ddc < n){
                    if (!visited[ddr][ddc] && map[ddr][ddc] != -1){
                        visited[ddr][ddc] = true;
                        if (map[ddr][ddc] == 0){
                            q.addLast(new int[] {ddr, ddc});
                        }
                    }
                }
            }
        }
    }
}