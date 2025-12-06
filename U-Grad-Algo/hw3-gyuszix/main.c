// Compile this assignment with: gcc -g -Wall main.c -o main
// Use this file to implement testing for your
// doubly linked list implementation
//
// Include parts of the C Standard Library
// These have been written by some other really
// smart engineers.
#include <stdio.h>   // For IO operations
#include <stdlib.h>  // for malloc/free
#include <string.h>

// Our library that we have written.
// Also, by a really smart engineer!
#include "my_dll.h"
// Note that we are locating this file
// within the same directory, so we use quotations
// and provide the path to this file which is within
// our current directory. 0x7E7

// ====================================================
// ================== Program Entry ===================
// ====================================================
int main() {
    printf("Testing team_insert function\n");

    team_t* team = create_team();
    printf("Created team!\n");

    // Insert at the front
    team_insert(team, 0, 10, "PlayerA");
    printf("Inserted PlayerA at position 0\n");

    // Insert at the back
    team_insert(team, 1, 20, "PlayerB");
    printf("Inserted PlayerB at position 1\n");

    // Insert in the middle
    team_insert(team, 1, 15, "PlayerC");
    printf("Inserted PlayerC at position 1\n");

    // Print results
    player_t* current = team->head;
    int pos = 0;
    while (current != NULL) {
        printf("Position %d: %s (%d)\n", pos, current->name, current->rosterNum);
        current = current->next;
        pos++;
    }

    // Free memory
    free_team(team);

    return 0;
}

