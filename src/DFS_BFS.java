
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.LinkedList;
import java.util.StringTokenizer;

// 인접 리스트로 그래프를 구성하고 DFS/BFS 방문 순서를 출력하는 예제
public class DFS_BFS {
    static LinkedList<Integer>[] adj;
    static boolean[] visited;
    static StringBuilder dfsarr = new StringBuilder();
    static StringBuilder bfsarr = new StringBuilder();

    public static void dfs(int v) { // DFS 함수
        visited[v] = true;
        dfsarr.append(v).append(' '); // 방문한 노드 추가
        for (int nx : adj[v]) {// 인접 노드 탐색
            if (!visited[nx]) // 방문하지 않은 노드라면
                dfs(nx); // 재귀적으로 다음 노드 탐색
        }
    }

    public static void bfs(int start) { // BFS 함수
        boolean[] vis = new boolean[adj.length];
        LinkedList<Integer> q = new LinkedList<>();
        q.add(start); // 시작 노드 큐에 추가
        vis[start] = true; // 시작 노드 방문 처리
        while (!q.isEmpty()) {
            int cur = q.removeFirst();
            bfsarr.append(cur).append(' '); // 방문한 노드 추가
            for (int nx : adj[cur]) { // 인접 노드 탐색
                if (!vis[nx]) { // 방문하지 않은 노드라면
                    vis[nx] = true;
                    q.add(nx); // 큐에 다음 노드 추가
                }
            }
        }
    }

    public static void main(String[] args) throws IOException {
        System.out.println("DFS_BFS");
        System.out.println("노드 수, 간선 수, 시작 노드 입력");
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken()); // 노드 수
        int M = Integer.parseInt(st.nextToken()); // 간선 수
        int V = Integer.parseInt(st.nextToken()); // 시작 노드

        adj = new LinkedList[N + 1];
        for (int i = 1; i <= N; i++)
            adj[i] = new LinkedList<>(); // 인접 리스트 초기화

        for (int i = 0; i < M; i++) {
            System.out.println("간선 입력 (예: 1 2)");
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken()); // a와 b는 양방향이므로 둘 다 추가
            int b = Integer.parseInt(st.nextToken());
            adj[a].add(b);
            adj[b].add(a);
        }
        for (int i = 1; i <= N; i++)
            Collections.sort(adj[i]);
        visited = new boolean[N + 1];
        dfs(V);
        bfs(V);
        System.out.println(dfsarr.toString());
        System.out.println(bfsarr.toString());
    }
}
