import java.io.*;
import java.util.*;

public class Test {
    static int n, m;
    static int[][] map;
    static int[][] res;
    static boolean[][] visited;
    static int[] dr = new int[] {-1, 1, 0, 0};
    static int[] dc = new int[] {0, 0, -1, 1};
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        map = new int[n][m];
        res = new int[n][m];
        visited = new boolean[n][m];

        for (int i = 0; i < n; i++){
            st = new StringTokenizer(br.readLine());

            for (int j = 0; j < m; j++){
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        showMap();
        bfs();
        showRes();
    }
    public static void showMap(){
        for (int i = 0; i < n; i++){
            for (int j = 0; j < m; j++){
                System.out.print(map[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void bfs(){
        ArrayDeque<int[]> q = new ArrayDeque<>();

        q.addLast(new int[] {0, 0});
        visited[0][0] = true;

        while (!q.isEmpty()){
            int[] cur = q.removeFirst();

            for (int i = 0; i < 4; i++){
                int ddr = cur[0] + dr[i];
                int ddc = cur[1] + dc[i];
                if (ddr >= 0 && ddr < n && ddc >= 0 && ddc < m){
                    if (!visited[ddr][ddc] && map[ddr][ddc] == 1){
                        visited[ddr][ddc] = true;
                        q.addLast(new int[] {ddr, ddc});
                        res[ddr][ddc] = res[cur[0]][cur[1]] + 1;
                    }
                }
            }
        }
    }
    public static void showRes(){
        for (int i = 0; i < n; i++){
            for (int j = 0; j < m; j++){
                System.out.print(res[i][j] + " ");
            }
            System.out.println();
        }
    }
}