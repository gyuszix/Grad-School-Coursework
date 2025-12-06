#ifndef DIJKSTRA_H
#define DIJKSTRA_H

/**
 * @file dijkstra.h
 * @brief Header file for Dijkstra's shortest path algorithm.
 *
 * Defines the maximum number of cities and the representation of infinity.
 * Declares the function used to compute the shortest path between two cities.
 */
#define MAX_CITIES 100
#define MY_INFINITY 2147483647 //about 2 trillion, since (2^31)-1 is what we can have
/**
 * Runs Dijkstra’s algorithm on the graph to find the shortest path.
 *
 * @param graph      The adjacency matrix that stores city-to-city distances.
 * @param num_cities How many cities are in the graph.
 * @param src        Index of the starting city.
 * @param dest       Index of the destination city.
 * @param distance   Pointer to store the total distance of the shortest path.
 * @param prev       Array used to reconstruct the path (tracks where we came from).
 * @return           1 if there’s a path from src to dest, 0 if not.
 */
int dijkstra(int graph[MAX_CITIES][MAX_CITIES], int num_cities, int src, int dest, int* distance, int prev[MAX_CITIES]);

#endif