#include <stdio.h>
#include "dijkstra.h"

int dijkstra(int graph[MAX_CITIES][MAX_CITIES], int num_cities, int src, int dest, int* distance, int prev[MAX_CITIES]) {
    int dist[MAX_CITIES];
    int visited[MAX_CITIES]; //we need this to avoid revisiting cities over and over 
    
    //init distance and visited matrix
    for (int i = 0; i < num_cities; i++) {
        dist[i] = MY_INFINITY;
        prev[i] = -1; //this is only indicative, will not use -1 index, that would possible but unpredictable in c
        visited[i] = 0;
    }

    dist[src] = 0;

    for (int count = 0; count < num_cities -1; count++) {
        int min_dist = MY_INFINITY;
        int best = -1; //best to visit right now


        // find city that has smallest distance
        for (int i = 0; i < num_cities; i++) {
            if (visited[i] == 0 && dist[i] < min_dist) {
                min_dist = dist[i];
                best = i;
            }
        }

        if (best == -1) {
            break; //not reachable
        }
        
        //flip visited flag
        visited[best] = 1;

        for (int neighbour = 0; neighbour < num_cities; neighbour++) {
            if (visited[neighbour] == 0 && graph[best][neighbour] != MY_INFINITY) {
                int different = dist[best] + graph[best][neighbour];
                if (different < dist[neighbour]) {
                    dist[neighbour] = different;
                    prev[neighbour] = best;
                }
            }
        }
    }

    if (dist[dest] == MY_INFINITY) {
        return 0; //not gonna work
    } else {
        *distance = dist[dest];
        return 1; //path exists
    }    
}