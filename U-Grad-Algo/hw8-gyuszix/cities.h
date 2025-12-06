#ifndef CITIES_H //this one is making sure there will be no compliation error
#define CITIES_H

/**
 * @file cities.h
 * Deals with reading city names from a file and helping us look up their index.
 * Mainly used to set up the graph with city names and convert names to indices.
 */

#define MAX_CITIES 100 // max length for cities 
#define MAX_NAME_LENGTH 26 //25 + 1 for that thing in C

/**
 * Loads city names from a file into a 2D array.
 *
 * @param filename File that has one city name per line.
 * @param cities   A 2D array to store the city names.
 * @return         The number of cities loaded, or -1 if it fails.
 */
int load_cities_into_matrix(const char* filename, char cities[MAX_CITIES][MAX_NAME_LENGTH]);


/**
 * Finds the index of a city by its name.
 *
 * @param name        Name of the city to look up.
 * @param cities      The array of city names.
 * @param num_cities  Total number of cities.
 * @return            Index of the city if found, -1 if not.
 */
int find_city_index(const char* name, char cities[MAX_CITIES][MAX_NAME_LENGTH], int num_cities);


#endif // CITIES_H