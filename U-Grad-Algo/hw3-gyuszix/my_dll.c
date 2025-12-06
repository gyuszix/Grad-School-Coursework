// =================== Support Code =================
// Doubly Linked List ( Team DLL ).SP
//
// - Refer to my_dll.h for the structure definitions.
// - Implement each of the functions to create a working DLL that represents a
// hockey team.
// - Do not change any of the function declarations
//   - (i.e. team_t* create_team() should not have additional arguments)
// - You should not have any 'printf' statements in your functions.
//   - (You may consider using these printf statements to debug,
//     but they should be removed from your final version)
//   - (You may write helper functions to help you debug your code such as
//   print_list etc. 0x7E7)
// ==================================================

#include "my_dll.h"  // Include the header file

#include <stdlib.h>
#include <string.h>

// Creates a Team
// Returns a pointer to a newly created Team.
// The Team should be initialized with data on the heap.
// (Think about what the means in terms of memory allocation)
// The Team fields should also be initialized to default values.
// Returns NULL if we could not allocate memory.
team_t* create_team() {
    team_t* myTeam = (team_t*)malloc(sizeof(team_t)); //this will allocate 20 + 4 (padding) bytes on the heap
    if (myTeam == NULL) return NULL; //making sure the malloc was succesful

    myTeam->activePlayers = 0; //this has to be zero since it's an int not a pointer
	myTeam->head = NULL;
	myTeam->tail = NULL;

    return myTeam;  // Note: This line is a 'filler' so the code compiles.
}

// Team DLL Empty
// Check if the team is empty
// Returns -1 if the team is NULL.
// Returns 1 if true (The team is completely empty)
// Returns 0 if false (the team DLL has at least one player enqueued)
int team_empty(team_t* l) {
    if (l == NULL) return -1;
    if (l->activePlayers > 0 ) return 0; //check if the pointer points to activePlayer value of more than 0
    return 1;  // if empty
}

// Function to create a new player
// Returns a pointer to a newly created player.
// The player should be initialized with data on the heap.
player_t* makePlayer(int roster, char* name) {
    player_t* newPlayer = (player_t*)malloc(sizeof(player_t)); //should malloc 
    if (newPlayer == NULL) return NULL;

    newPlayer->name = (char*)malloc(21 * sizeof(char)); //21 to include null terminator
    if (newPlayer->name == NULL) {
        free(newPlayer); //if malloc fails we have to free up the struct
        return NULL; //and return NULL
    } 

    newPlayer->rosterNum = roster;
    strcpy(newPlayer->name, name); 

    newPlayer->next = NULL;
    newPlayer->previous = NULL;

    return newPlayer;  //should return the newPlayer
}

// push a new player to the front of the DLL ( before the first player in the
// list). Returns -1 if DLL is NULL. Returns 1 on success Returns 0 on failure (
// i.e. we couldn't allocate memory for the new player) (i.e. the memory
// allocation for a new player failed).
int team_push_front(team_t* l, int roster, char* name) {
    if (l == NULL) return -1; //checks if the struct doesn't exist

    player_t* newPlayer = makePlayer(roster, name);
    if (newPlayer == NULL) return 0; //if making the player fails 

    if (l->activePlayers == 0){
        l->head = newPlayer;
        l->tail = newPlayer;
    } else {
        newPlayer->next = l->head;
        l->head->previous = newPlayer;
        l->head = newPlayer; 
    }
    l->activePlayers += 1;
    return 1; //success
}

// push a new player to the end of the team DLL (after the last player in the
// list). Returns -1 if DLL is NULL. Returns 1 on success Returns 0 on failure (
// i.e. we couldn't allocate memory for the new player) (i.e. the memory
// allocation for a new player failed).
int team_push_back(team_t* l, int roster, char* name) {
    if (l == NULL) return -1; //checks if the struct doesn't exist

    player_t* newPlayer = makePlayer(roster, name);
    if (newPlayer == NULL) return 0; //if making the player fails 

    if (l->activePlayers == 0){
        l->head = newPlayer;
        l->tail = newPlayer;
    } else {
        newPlayer->previous = l->tail;
        l->tail->next = newPlayer;
        l->tail = newPlayer; //this might cause an issue
    }
    l->activePlayers += 1;


    return 1;  // if all is well
}

// Returns the first player in the DLL and also removes it from the team.
// Returns NULL if the Team is NULL.
// Returns NULL on failure, i.e. there is no one to pop from the team.
// Assume roster numbers are always greater than zero
player_t* team_pop_front(team_t* t) {
    if (t == NULL || t->activePlayers == 0) return NULL;

    player_t* popped_player = t->head;

    if (t->activePlayers == 1) {
        t->head = NULL;
        t->tail = NULL;
    }else {
        t->head = t->head->next;
        t->head->previous = NULL; //this might cause an issue
    }
    t->activePlayers -= 1;


    return popped_player;
}

// Returns the last player in the Team, and also removes it from the list.
// Returns NULL if the Team is NULL.
// Returns NULL on failure, i.e. there is no one to pop from the Team.
// Assume roster numbers are always greater than zero
player_t* team_pop_back(team_t* t) {
    if (t == NULL || t->activePlayers == 0) return NULL;

    player_t* popped_player = t->tail;

    if (t->activePlayers == 1) {
        t->head = NULL;
        t->tail = NULL;
    }else {
        t->tail = t->tail->previous;
        t->tail->next = NULL;
    }
    t->activePlayers -= 1;

    return popped_player;
}

// Inserts a new player before the player at the specified position.
// Returns -1 if the list is NULL
// Returns 1 on success
// Retruns 0 on failure:
//  * we couldn't allocate memory for the new player
//  * we tried to insert at a negative location.
//  * we tried to insert past the size of the list
//   (inserting at the size should be equivalent of calling push_back).
int team_insert(team_t* t, int pos, int roster, char* name) {
    if (t == NULL) return -1;
    if (pos < 0 || pos > t->activePlayers) return 0;

   if (pos == 0) {
        return team_push_front(t, roster, name);
    }

    if (pos == t->activePlayers) {
        return team_push_back(t, roster, name);
    }

    player_t* newPlayer = makePlayer(roster, name);
    if (newPlayer == NULL) return 0;

    player_t* current = t->head; // start at 0
    for (int i = 0; i < pos; i++) {
        current = current->next;
    }

    newPlayer->next = current;
    newPlayer->previous = current->previous;


    if (current->previous != NULL) {
        current->previous->next = newPlayer;
    } else {
        t->head = newPlayer;  // **Ensure new head is updated if at position 0**
    }

    current->previous = newPlayer;

    t->activePlayers += 1; //i don't know if this will work, kind of tough

    return 1;  // success
}

// Returns the roster number of the player at position pos starting at 0
// ( 0 being the first item )
// Returns -1 if the list is NULL
//  (does not remove the item)
// Returns 0 on failure:
//  * we tried to get at a negative location.
//  * we tried to get past the size of the list
// Assume roster numbers are always greater than zero
int team_list_get(team_t* t, int pos) {
    if (t == NULL) return -1;
    if (pos < 0 || pos >= t->activePlayers) return 0;

    player_t* current = t->head;
    for (int i = 0; i < pos; i++) {
        current = current->next;
    }

    return current->rosterNum;  
}

// Removes the player at position pos starting at 0 ( 0 being the first item )
// Returns NULL if the list is NULL
// Returns NULL on failure:
//  * we tried to remove at a negative location.
//  * we tried to remove get past the size of the list
// Assume no negative numbers in the list or the number zero.
// Otherwise returns the player deleted
player_t* team_list_remove(team_t* t, int pos) {
    if (t == NULL || pos < 0 || pos >= t->activePlayers) return NULL;

    if (pos == 0) return team_pop_front(t); //same as pop from the beginning
    if (pos == t->activePlayers - 1) return team_pop_back(t);

    //traverse
    player_t* current = t->head;
    for (int i = 0; i < pos; i++) {
        current = current->next;
    }

    current->previous->next = current->next;
    current->next->previous = current->previous;

    t->activePlayers -=1;

    return current;  
}

// Team Size
// Returns -1 if the Team is NULL.
// Queries the current size of a team
int team_size(team_t* t) { //  PLS BE MORE CLEAR ABOUT EXPECTATIONS
    if (t == NULL) return -1;

    return t->activePlayers;  
}

// BONUS function - not required for HW
// no extra credit is given for this function
// Team DLL Sort
// Returns -1 if the Team is NULL.
// sorts the team by roster number, putting the players in order
// with the smallest roster number at the head of the list,
// in ascending order
// only work on this if you're all done with everything else tested!!
void team_sort(team_t* t) {
    //No thanks 
}

// Free Team DLL
// Removes a Team and all of its players (...and their names!!...) from memory.
// This should be called before the program terminates.
void free_team(team_t* t) {
    if (t == NULL) return;

    player_t* current = t->head;
    while (current != NULL) {
        player_t* next = current->next; 

        free(current->name);
        free(current);

        current = next;
    }

    free(t);
}
