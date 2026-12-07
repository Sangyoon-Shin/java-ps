package TopologicalSort;

import java.io.*;
import java.util.*;

public class BOJ2252 {
    static int n, m, a, b;
    static int[] in;
    static ArrayList<Integer>[] connection;
    public static void main(String[] args) throws IOException{

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        in = new int[n + 1];
        connection = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++){
            connection[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++){
            st = new StringTokenizer(br.readLine());
            a = Integer.parseInt(st.nextToken());
            b = Integer.parseInt(st.nextToken());
            in[b]++;
            // 연결된 것까지 표현해야함.
            connection[a].add(b);
        }

        // 1. 진입차수 0인 노드 다 넣고
        ArrayDeque<Integer> q = new ArrayDeque<>();
        for (int i = 1; i <= n; i++){
            if (in[i] == 0){
                q.offerLast(i);
            }
        }

        StringBuilder sb = new StringBuilder();
        // 2. 연결된 노드의 진입차수 확인하면서 -1 했을 때 0이면 넣기
        while (!q.isEmpty()){
            int cur = q.pollFirst();
            sb.append(cur).append(" ");
            for (int next : connection[cur]){
                in[next]--;
                if (in[next] <= 0){
                    q.offerLast(next);
                }
            }
        }

        // 3. 종료된 상태에서 아직도 진입차수가 0이상인 애들 독립적으로 처리
        for (int i = 1; i <= n; i++){
            if (in[i] > 0){
                sb.append(i).append(" ");
            }
        }
        System.out.println(sb);
    }
}
