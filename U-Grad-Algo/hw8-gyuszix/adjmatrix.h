#ifndef ADJMATRIX_H
#define ADJMATRIX_H

/**
 * @file adjmatrix.h
 * Handles setting up and updating the adjacency matrix that stores distances between cities.
 * Used to represent the graph for Dijkstra's algorithm.
 */

#define MAX_CITIES 100
#define MY_INFINITY 2147483647 //about 2 trillion, since (2^31)-1 is what we can have


/**
 * Initializes the graph as an adjacency matrix.
 * Sets 0 for self-to-self, and MY_INFINITY everywhere else.
 *
 * @param graph       The matrix to fill.
 * @param num_cities  Total number of cities.
 */
void create_graph(int graph[MAX_CITIES][MAX_CITIES], int num_cities);

/**
 * Adds a connection (edge) between two cities in the matrix.
 *
 * @param graph   The graph matrix.
 * @param src     Index of the source city.
 * @param dest    Index of the destination city.
 * @param weight  Distance between the two cities.
 */
void add_edge(int graph[MAX_CITIES][MAX_CITIES], int src, int dest, int weight);
    //graph[src][dest] = weight; //distane is weight this one is only for .c file

#endif // ADJMATRIX_H