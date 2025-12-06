#include <stdio.h>
#include <string.h>
#include "cities.h" //this took me a while to realise why it wouldn't work


/**
 * Load the city names from the file provided into the our matrix
 * Return -1 if it fails 
 */

 int load_cities_into_matrix(const char* filename, char cities[MAX_CITIES][MAX_NAME_LENGTH]) {
    FILE* file = fopen(filename, "r");
    if (file == NULL) { //check if doesn't exist
        perror("File couldn't be read"); //print error
        return -1; //return -1 so we know it failed
    }

    
    int city_index_count = 0;
    //loop for reading line by line, strips newline characters from each file, only runs until we have city spots
    while (fgets(cities[city_index_count], MAX_NAME_LENGTH, file) && city_index_count < MAX_CITIES) {
        size_t len = strlen(cities[city_index_count]);
        if (len > 0 && cities[city_index_count][len - 1] == '\n') {
            cities[city_index_count][len - 1] = '\0';
        }
        city_index_count++;       
    }

    fclose(file);
    return city_index_count;
}

int find_city_index(const char* name, char cities[MAX_CITIES][MAX_NAME_LENGTH], int num_cities) {
    for (int i = 0; i < num_cities; i++) {
        if (strcmp(name, cities[i]) == 0) {
            return i;
        }
    }
    return -1; //wasn't there
}
