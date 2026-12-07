package SWEA.Test;

import java.io.*;
import java.util.*;

public class SWEA5648 {
    static class Unit {
        int x;
        int y;
        int dir;
        int e;

        Unit(int x, int y, int dir, int e) {
            this.x = x;
            this.y = y;
            this.dir = dir;
            this.e = e;
        }
    }
    static final int N = 4001;
    static int t, n;
    static int[][] map = new int[N][N];
    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        t = Integer.parseInt(br.readLine());

        for (int tc = 1; tc <= t; tc++){

            int totalE = 0;
            int n = Integer.parseInt(br.readLine()); // 원자 개수
            ArrayDeque<Unit> q = new ArrayDeque<>();

            for (int i = 0; i < n; i++){
                st = new StringTokenizer(br.readLine());

                int x = (Integer.parseInt(st.nextToken()) + 1000) << 1;
                int y = (Integer.parseInt(st.nextToken()) + 1000) << 1;
                int dir = Integer.parseInt(st.nextToken());
                int e = Integer.parseInt(st.nextToken());

                map[y][x] = e;
                q.offerLast(new Unit(x, y, dir, e));

            }

            while (!q.isEmpty()){
                Unit cur = q.pollFirst();

                // 내가 가지고 있던 에너지랑 다른지 확인하기
                if (map[cur.y][cur.x] != cur.e){
                    // 충돌한 상황
                    totalE += map[cur.y][cur.x];
                    map[cur.y][cur.x] = 0;
                    continue;
                }

                // 충돌 상황 아니면 지금 원자 이동
                map[cur.y][cur.x] = 0;
                int nr = cur.y + dr[cur.dir];
                int nc = cur.x + dc[cur.dir];

                if (nr < 0 || nr >= N || nc < 0 || nc >= N) continue;

                cur.x = nc;
                cur.y = nr;


                q.offer(cur);
            }
            System.out.println("#" + tc + " " + totalE);
        }
    }

}

