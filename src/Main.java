import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

// 실행할 알고리즘 예제를 선택해 각 메인 함수로 전달하는 진입점
public class Main {
    public static void main(String[] args) throws IOException {
        System.err.println("1. DFS_BFS");
        System.err.println("2. Dijkstra");
        System.err.println("3. Heap");
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int choice = Integer.parseInt(br.readLine());
        switch (choice) {
            case 1:
                DFS_BFS.main(args);
                break;
            case 2:
                Dijkstra.main(args);
                break;
            case 3:
                Heap.main(args);
                break;
            default:
                System.out.println("다시골라");
        }
    }
}