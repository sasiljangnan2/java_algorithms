import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        System.err.println("1. DFS_BFS");
        System.err.println("2. Dijkstra");
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int choice = Integer.parseInt(br.readLine());
        switch (choice) {
            case 1:
                DFS_BFS.main(args);
                break;
            case 2:
                Dijkstra.main(args);
                break;
            default:
                System.out.println("다시골라");
        }
    }
}