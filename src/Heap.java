
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
// 배열 기반 최대 힙 삽입/삭제 연산을 직접 구현한 예제
public class Heap {
    static void swap(int[] heap, int i, int j) { // 두 원소의 위치를 바꾸는 함수
        int tmp = heap[i];
        heap[i] = heap[j];
        heap[j] = tmp;
    }

    static void insert(int[] heap, int size, int x) { // 힙에 원소를 추가하는 함수
        heap[++size] = x;
        int idx = size;
        while (idx > 1) {
            int parent = idx / 2;
            if (heap[parent] < heap[idx]) { // 부모 노드가 자식 노드보다 작으면 교환
                swap(heap, parent, idx);
                idx = parent;
            } else
                break;
        }
    }

    static void delete(int[] heap, int size) { // 힙에서 최대 원소를 제거하는 함수
        heap[1] = heap[size--]; 
        int idx = 1;
        while (idx * 2 <= size) {
            int left = idx * 2;
            int right = idx * 2 + 1;
            int max = left;
            if (right <= size && heap[right] > heap[left]) { // 오른쪽 자식이 왼쪽 자식보다 크면 오른쪽을 최대값으로 설정
                max = right;
            }
            if (heap[idx] < heap[max]) { // 부모 노드가 자식 노드보다 작으면 교환
                swap(heap, idx, max);
                idx = max;
            } else
                break;
        }
    }
    public static void main(String[] args) throws IOException {
        System.out.println("Heap");
        System.out.println("명령 수 입력");
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int N = Integer.parseInt(br.readLine());
        int size = 0;
        int[] heap = new int[N + 1];

        for (int i = 0; i < N; i++) {
            System.out.println("명령 입력 (0: 최대값 출력 및 제거, 양수: 힙에 추가)");
            int x = Integer.parseInt(br.readLine());
            if (x == 0) {
                if (size == 0) {
                    sb.append(0).append("\n");
                } else {
                    sb.append(heap[1]).append("\n");
                    delete(heap, size);
                    size--;
                }
            } else {
                insert(heap, size, x);
                size++;
            }
        }
        System.out.print(sb.toString());
    }
}
