import java.util.*;

public class BFS {
    public static void main(String[] args) {

        int[][] graph = {
            {0,1,1,0,0},
            {1,0,0,1,1},
            {1,0,0,0,1},
            {0,1,0,0,0},
            {0,1,1,0,0}
        };

        boolean[] visited = new boolean[5];
        Queue<Integer> queue = new LinkedList<>();

        visited[0] = true;
        queue.add(0);

        System.out.println("BFS Traversal:");

        while (!queue.isEmpty()) {
            int vertex = queue.poll();
            System.out.print(vertex + " ");

            for (int i = 0; i < 5; i++) {
                if (graph[vertex][i] == 1 &&
                    !visited[i]) {

                    visited[i] = true;
                    queue.add(i);
                }
            }
        }
    }
}
