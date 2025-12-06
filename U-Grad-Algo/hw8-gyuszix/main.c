/**
 * @file main.c
 * This program reads city names and distances from input files,
 * builds a graph (as an adjacency matrix), and finds the shortest
 * path between two specified cities using Dijkstra's algorithm.
 *
 * Usage: ./main -c <cities_file> -d <distances_file> -f <city_from> -t <city_to>
 */




#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>

#include "cities.h"
#include "adjmatrix.h"
#include "dijkstra.h"


/**
 * Print the shortest path from the source to destination 
 * I wasn't sure if we could have functions outside of where it said //your code here
 */
void print_path(int prev[], int city, char cities[MAX_CITIES][MAX_NAME_LENGTH]) {
    if (prev[city] != -1) {
        print_path(prev, prev[city], cities); // recurse backwards
    }
    printf("%s\n", cities[city]); // print city on way back out
}

/**
 * @brief The main of the program
 *
 * Parses command-line arguments, loads city and distance data,
 * builds the graph, runs Dijkstra's algorithm, and prints the result.
 */
int main(int argc, char* argv[]) {

    char* fileNameCities = NULL;
    char* fileNameDistances = NULL;
    char* cityFrom = NULL;
    char* cityTo = NULL;

    // This code is provided to read the command line arguments
    for (int i = 1; i < argc; i++) {
        if (strcmp(argv[i], "-c") == 0) {
            if (i + 1 < argc) {
                fileNameCities = argv[++i];
            } else {
                printf("Missing argument for -c\n");
                return 1;
            }
        } else if (strcmp(argv[i], "-d") == 0) {
            if (i + 1 < argc) {
                fileNameDistances = argv[++i];
            } else {
                printf("Missing argument for -d\n");
                return 1;
            }
        } else if (strcmp(argv[i], "-f") == 0) {
            if (i + 1 < argc) {
                cityFrom = argv[++i];
            } else {
                printf("Missing argument for -f\n");
                return 1;
            }
        } else if (strcmp(argv[i], "-t") == 0) {
            if (i + 1 < argc) {
                cityTo = argv[++i];
            } else {
                printf("Missing argument for -t\n");
                return 1;
            }
        } else {
            printf("Unknown argument: %s\n", argv[i]);
            return 1;
        }
    }
    //check to see if everythign is here and can be x
    if (!fileNameCities || !fileNameDistances || !cityFrom || !cityTo) {
        printf("Usage: %s -c <cities_file> -d <distances_file> -f <city_from> -t <city_to>\n", argv[0]);
        return 1;
    }

    //setup for parsing
    char cities[MAX_CITIES][MAX_NAME_LENGTH];
    int graph[MAX_CITIES][MAX_CITIES];
    int prev[MAX_CITIES];
    int total_distance;

    //load cities from file and stuff
    int num_cities = load_cities_into_matrix(fileNameCities, cities);
    if (num_cities == -1) return 1;

    create_graph(graph, num_cities);
    //open file and read the d
    FILE* dist_file = fopen(fileNameDistances, "r"); // open the distances file
    if (!dist_file) {
        perror("wont work"); // print error if file fails
        return 1;
    }

    //add edges based on input file 
    char cityA[MAX_NAME_LENGTH], cityB[MAX_NAME_LENGTH];
    int weight;
    while (fscanf(dist_file, "%s %s %d", cityA, cityB, &weight) == 3) { // read the lines 
        int src = find_city_index(cityA, cities, num_cities); // get index of source city
        int dest = find_city_index(cityB, cities, num_cities); // get index of destination city
        if (src != -1 && dest != -1) {
            add_edge(graph, src, dest, weight); // add edge to the graph
        }
    }
    fclose(dist_file); // close the distances file

    // === Dijkstra shortest path ===
    int src_index = find_city_index(cityFrom, cities, num_cities);
    int dest_index = find_city_index(cityTo, cities, num_cities);

    if (src_index == -1 || dest_index == -1) { // if either city not found
        printf("There is no path %s to %s\n", cityFrom, cityTo); 
        return 0;
    }
    //Run Dijkstra
    int path_found = dijkstra(graph, num_cities, src_index, dest_index, &total_distance, prev);
    //printf("Dijkstra returned: %d\n", path_found);  // Debug
    
    //output
    if (path_found) {
        printf("Origin: %s\n", cities[src_index]);
        printf("Destination: %s\n", cities[dest_index]);
        printf("Distance: %d\n", total_distance);
        printf("Path cities:\n");
        print_path(prev, dest_index, cities);
    } else {
        printf("No path found from %s to %s\n", cities[src_index], cities[dest_index]);
    }

    return 0;
    }
