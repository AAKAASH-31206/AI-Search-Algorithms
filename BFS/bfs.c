#include <stdio.h>

int main() {
    int graph[5][5] = {
        {0,1,1,0,0},
        {1,0,0,1,1},
        {1,0,0,0,1},
        {0,1,0,0,0},
        {0,1,1,0,0}
    };

    int visited[5] = {0};
    int queue[5], front = 0, rear = 0;
    int start = 0, i;

    visited[start] = 1;
    queue[rear++] = start;

    printf("BFS Traversal: ");

    while (front < rear) {
        int vertex = queue[front++];
        printf("%d ", vertex);

        for (i = 0; i < 5; i++) {
            if (graph[vertex][i] == 1 &&
                !visited[i]) {
                visited[i] = 1;
                queue[rear++] = i;
            }
        }
    }

    return 0;
}
