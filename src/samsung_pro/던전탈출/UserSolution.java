package samsung_pro.던전탈출;

import java.util.*;

class UserSolution {

    private static final int WALL = 1;

    private static final int[] DR = {-1, 1, 0, 0};
    private static final int[] DC = {0, 0, -1, 1};

    private int n;
    private int maxStamina;

    // 원본 던전 지도
    // 0: 이동 가능
    // 1: 벽
    private int[][] dungeon;

    // 해당 좌표에 설치된 게이트
    // 게이트가 없으면 null
    private Gate[][] gateAt;

    // gateID로 게이트를 찾기 위한 Map
    private Map<Integer, Gate> gateById;

    /*
     * addGate()에서 사용하는 BFS 자료구조
     *
     * 매번 boolean[][]을 새로 만들거나 초기화하지 않고
     * 방문 번호를 증가시키는 방식으로 재사용한다.
     */
    private int[][] bfsVisited;
    private int bfsStamp;

    // BFS에서 객체 생성을 줄이기 위한 배열 큐
    private int[] cellQueue;
    private int[] depthQueue;

    /*
     * 다익스트라에서도 모든 게이트의 거리를 초기화하지 않고
     * 탐색 번호를 이용한다.
     */
    private int dijkstraStamp;


    /*
     * 하나의 게이트를 나타내는 정점
     */
    private static class Gate {

        int id;
        int row;
        int col;

        /*
         * 인접한 게이트 -> 두 게이트 사이 최단거리
         *
         * 두 게이트 사이의 거리가 maxStamina 이하인 경우에만
         * 간선이 만들어진다.
         */
        Map<Gate, Integer> edges = new HashMap<>();

        /*
         * 다익스트라에서 사용할 값
         *
         * searchStamp가 현재 탐색 번호와 같을 때만
         * minTime이 유효하다.
         */
        int searchStamp;
        int minTime;

        Gate(int id, int row, int col) {
            this.id = id;
            this.row = row;
            this.col = col;
        }
    }


    /*
     * 다익스트라 우선순위 큐에 넣을 상태
     */
    private static class State implements Comparable<State> {

        Gate gate;
        int time;

        State(Gate gate, int time) {
            this.gate = gate;
            this.time = time;
        }

        @Override
        public int compareTo(State other) {
            return Integer.compare(this.time, other.time);
        }
    }


    /*
     * 새로운 테스트 케이스 초기화
     */
    void init(int N, int mMaxStamina, int[][] mMap) {

        n = N;
        maxStamina = mMaxStamina;

        /*
         * Main에서 전달하는 mMap은 다음 테스트 케이스에서도
         * 재사용되므로 반드시 복사해서 보관한다.
         */
        dungeon = new int[n][n];

        for (int row = 0; row < n; row++) {
            dungeon[row] = Arrays.copyOf(mMap[row], n);
        }

        gateAt = new Gate[n][n];
        gateById = new HashMap<>();

        bfsVisited = new int[n][n];

        /*
         * BFS가 최악의 경우 전체 맵을 방문할 수 있으므로
         * N * N 크기로 한 번만 생성한다.
         */
        cellQueue = new int[n * n];
        depthQueue = new int[n * n];

        bfsStamp = 0;
        dijkstraStamp = 0;
    }


    /*
     * 새로운 게이트 추가
     */
    void addGate(int mGateID, int mRow, int mCol) {

        /*
         * 일반적으로 문제에서 현재 존재하지 않는 ID만
         * 추가한다고 보장한다.
         *
         * 같은 ID가 들어오더라도 안전하게 처리한다.
         */
        if (gateById.containsKey(mGateID)) {
            removeGate(mGateID);
        }

        Gate addedGate = new Gate(mGateID, mRow, mCol);

        gateById.put(mGateID, addedGate);
        gateAt[mRow][mCol] = addedGate;

        /*
         * 새 게이트에서 최대 스태미나 거리만큼 BFS해서
         * 직접 이동할 수 있는 기존 게이트와 간선을 연결한다.
         */
        connectReachableGates(addedGate);
    }


    /*
     * 새로 추가된 게이트와 직접 이동 가능한 게이트를 찾는다.
     *
     * 여기서는 게이트를 만나도 BFS 거리를 초기화하지 않는다.
     *
     * 예:
     * A → B → C
     *
     * B에서 스태미나가 회복되는 것은 최종적으로 게이트 그래프에서
     * A-B, B-C 두 간선을 이용하는 것으로 표현된다.
     */
    private void connectReachableGates(Gate addedGate) {

        int currentStamp = ++bfsStamp;

        int head = 0;
        int tail = 0;

        // 좌표를 row * n + col 형태로 저장한다.
        cellQueue[tail] = addedGate.row * n + addedGate.col;
        depthQueue[tail] = 0;
        tail++;

        bfsVisited[addedGate.row][addedGate.col] = currentStamp;

        while (head < tail) {

            int cell = cellQueue[head];
            int distance = depthQueue[head];
            head++;

            /*
             * 이미 최대 스태미나만큼 이동했으면
             * 현재 위치에서 더 이동할 수 없다.
             */
            if (distance == maxStamina) {
                continue;
            }

            int row = cell / n;
            int col = cell % n;

            for (int direction = 0; direction < 4; direction++) {

                int nextRow = row + DR[direction];
                int nextCol = col + DC[direction];

                // 범위 검사
                if (nextRow < 0 || nextRow >= n ||
                        nextCol < 0 || nextCol >= n) {
                    continue;
                }

                // 벽은 통과할 수 없다.
                if (dungeon[nextRow][nextCol] == WALL) {
                    continue;
                }

                // 이번 BFS에서 이미 방문한 칸
                if (bfsVisited[nextRow][nextCol] == currentStamp) {
                    continue;
                }

                bfsVisited[nextRow][nextCol] = currentStamp;

                int nextDistance = distance + 1;

                cellQueue[tail] = nextRow * n + nextCol;
                depthQueue[tail] = nextDistance;
                tail++;

                /*
                 * 이동한 위치에 기존 게이트가 있다면
                 * 새 게이트와 양방향 간선을 만든다.
                 *
                 * BFS이므로 처음 도착한 거리가 최단거리다.
                 */
                Gate otherGate = gateAt[nextRow][nextCol];

                if (otherGate != null && otherGate != addedGate) {

                    addedGate.edges.put(otherGate, nextDistance);
                    otherGate.edges.put(addedGate, nextDistance);
                }
            }
        }
    }


    /*
     * 게이트 제거
     */
    void removeGate(int mGateID) {

        Gate removedGate = gateById.remove(mGateID);

        // 문제에서 유효한 ID만 준다면 필요 없는 방어 코드
        if (removedGate == null) {
            return;
        }

        // 좌표에서 게이트 제거
        gateAt[removedGate.row][removedGate.col] = null;

        /*
         * 연결된 다른 게이트에서도
         * 제거되는 게이트와의 간선을 삭제한다.
         */
        for (Gate neighbor : removedGate.edges.keySet()) {
            neighbor.edges.remove(removedGate);
        }

        removedGate.edges.clear();

        /*
         * dungeon은 수정하지 않는다.
         *
         * 게이트가 제거된 칸은 원래 이동 가능한 통로였으므로
         * gateAt만 null로 변경하면 된다.
         */
    }


    /*
     * 두 게이트 사이의 최소 이동 시간
     */
    int getMinTime(int mStartGateID, int mEndGateID) {

        Gate startGate = gateById.get(mStartGateID);
        Gate endGate = gateById.get(mEndGateID);

        if (startGate == null || endGate == null) {
            return -1;
        }

        if (startGate == endGate) {
            return 0;
        }

        return dijkstra(startGate, endGate);
    }


    /*
     * 게이트 그래프에서 다익스트라 수행
     *
     * 간선 가중치가 게이트 사이의 이동 거리이기 때문에
     * 일반 BFS가 아니라 다익스트라가 필요하다.
     */
    private int dijkstra(Gate startGate, Gate endGate) {

        int currentStamp = ++dijkstraStamp;

        PriorityQueue<State> pq = new PriorityQueue<>();

        startGate.searchStamp = currentStamp;
        startGate.minTime = 0;

        pq.offer(new State(startGate, 0));

        while (!pq.isEmpty()) {

            State current = pq.poll();

            Gate currentGate = current.gate;
            int currentTime = current.time;

            /*
             * 같은 게이트가 우선순위 큐에 여러 번 들어간 경우
             * 과거의 더 긴 경로를 무시한다.
             */
            if (currentGate.searchStamp != currentStamp ||
                    currentTime != currentGate.minTime) {
                continue;
            }

            /*
             * 다익스트라에서 우선순위 큐로 꺼낸 순간
             * 해당 게이트까지의 최단거리가 확정된다.
             */
            if (currentGate == endGate) {
                return currentTime;
            }

            for (Map.Entry<Gate, Integer> edge
                    : currentGate.edges.entrySet()) {

                Gate nextGate = edge.getKey();
                int moveTime = edge.getValue();

                int nextTime = currentTime + moveTime;

                /*
                 * 이번 다익스트라에서 처음 발견한 게이트이거나,
                 * 기존 경로보다 짧은 경로를 발견한 경우
                 */
                if (nextGate.searchStamp != currentStamp ||
                        nextTime < nextGate.minTime) {

                    nextGate.searchStamp = currentStamp;
                    nextGate.minTime = nextTime;

                    pq.offer(new State(nextGate, nextTime));
                }
            }
        }

        // 목적지 게이트에 도달할 수 없음
        return -1;
    }
}