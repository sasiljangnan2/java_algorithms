import java.io.InputStreamReader;
import java.nio.Buffer;
import java.util.*;
public class Dijkstra {
    static class Edge {
        int to, cost;
        Edge(int to, int cost) {
            this.to = to;
            this.cost = cost;
        }
    }
    
    static class Node implements Comparable<Node> { // 우선순위 큐에 사용할 노드 클래스
        int vertex, distance;
        Node(int vertex, int distance) {
            this.vertex = vertex;
            this.distance = distance;
        }
        @Override // 거리 기준으로 노드 비교
        public int compareTo(Node other) {
            return Integer.compare(this.distance, other.distance); // 거리가 짧은 노드가 우선   
        }
    }
    
    // 다익스트라 알고리즘
    static void dijkstra(int start, int n, List<List<Edge>> graph, int end) {
        int[] dist = new int[n + 1];
        boolean[] visited = new boolean[n + 1];
        
        // 거리 배열 초기화
        for (int i = 1; i <= n; i++) {
            dist[i] = Integer.MAX_VALUE;
        }
        dist[start] = 0;
        
        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.offer(new Node(start, 0));// 시작 노드 큐에 추가
        
        while (!pq.isEmpty()) { 
            Node current = pq.poll();
            int u = current.vertex;
            
            if (visited[u]) continue;
            visited[u] = true;
            
            // 인접한 모든 노드 확인
            for (Edge edge : graph.get(u)) {
                int v = edge.to;
                int cost = edge.cost;
                
                // 더 짧은 경로 발견
                if (dist[u] + cost < dist[v]) {
                    dist[v] = dist[u] + cost;
                    pq.offer(new Node(v, dist[v])); // 업데이트된 거리로 큐에 추가
                }
            }
        }
        System.out.println(dist[end]);
    }

    public static void main(String[] args) {
        System.out.println("Dijkstra");
        System.out.println("노드 수, 간선 수 입력");
       BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n = Integer.parseInt(br.readLine()); // 노드 수
        int m = Integer.parseInt(br.readLine()); // 간선 수
        List<List<Edge>> graph = new ArrayList<>();
        
        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int i = 0; i < m; i++) {
            System.out.println("간선 입력 (예: 1 2 3)");
            String[] input = br.readLine().split(" ");
            int u = Integer.parseInt(input[0]);
            int v = Integer.parseInt(input[1]);
            int cost = Integer.parseInt(input[2]);
            graph.get(u).add(new Edge(v, cost));
        }
        System.out.println("시작 노드, 도착 노드 입력");
        String[] nodes = br.readLine().split(" ");
        int start = Integer.parseInt(nodes[0]); // 시작 노드
        int end = Integer.parseInt(nodes[1]);   // 도착 노드
        dijkstra(start, n, graph, end);
    }
}
