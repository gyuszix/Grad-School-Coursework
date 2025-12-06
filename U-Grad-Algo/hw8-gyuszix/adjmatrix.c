#include "adjmatrix.h"


/**
 * iterate through all the matrix
 * distance to itself is 0 
 * distance to but itself is 2 trillion
 */
void create_graph(int graph[MAX_CITIES][MAX_CITIES], int num_cities) {
    for (int i = 0; i < num_cities; i++) {
        for (int j = 0; j < num_cities; j++) {
            if (i == j) {
                graph[i][j] = 0;
            } else {
                graph[i][j] = MY_INFINITY;
            }
        }
    }
}


void add_edge(int graph[MAX_CITIES][MAX_CITIES], int src, int dest, int weight) {
    graph[src][dest] = weight; //get distance based on src and dest
}