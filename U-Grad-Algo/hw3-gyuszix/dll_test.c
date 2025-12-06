// Note: This is not an exhaustive test suite, but gives you the idea
//       of some tests you might want to create.
//       Adding more tests and slowly making them more and more complicated
//       as you develop your library is recommended.
//
// Compile this assignment with: gcc -g -Wall dll_test.c -o dll_test
//
// Run with: ./dll_test
// Then run with valgrind ./dll_test
// And don't forget valgrind -s ./dll_test!
//
// Comment out tests that you're not ready to run yet
// add them back in as you finish functions.
// You can also add tests as you go to make sure
// the functions you have written are working.
//
//
// Include parts of the C Standard Library
// Do not add any additional libraries
#include <stdio.h>   // For IO operations
#include <stdlib.h>  // for malloc/free
#include <string.h>  //for strings

// Our library that we have written.
// Also, by a really smart engineer!
#include "my_dll.h"
// Note that we are locating this file
// within the same directory, so we use quotations
// and provide the path to this file which is within
// our current directory.

// A sample collection of tests for your program
// We will be adding our own to test your program.

// Tests creation and deletion of list
// Ideally does not cause any segfaults, and this
// is considered passing.
// Dll should also be empty.
int unitTest0(int status) {
    int passed = 0;
    team_t* test = create_team();
    if (team_empty(test)) {
        passed = 1;
    }
    free_team(test);

    return passed;
}

// Tests push_front and size functions with 1 player
int unitTest1(int status) {
    int passed = 0;
    team_t* test = create_team();
    char player[20] = "Pettersson";
    team_push_front(test, 40, player);
    if (1 == team_size(test)) {
        passed = 1;
    } else {
        passed = 0;
    }
    free_team(test);

    return passed;
}

// Tests push_back and size functions with 1 player
int unitTest2(int status) {
    int passed = 0;
    team_t* test = create_team();
    char player[20] = "Horvat";

    team_push_back(test, 142, player);
    if (1 == team_size(test)) {
        passed = 1;
    } else {
        passed = 0;
    }
    free_team(test);

    return passed;
}

// Test: Insert at different positions
int unitTest3(int status) {
    int passed = 0;
    team_t* test = create_team();
    
    team_insert(test, 0, 10, "Ichigo");  // Insert at head
    team_insert(test, 1, 20, "Byakuya");  // Insert at tail
    team_insert(test, 1, 15, "Rukia");  // Insert at middle

    if (team_list_get(test, 0) == 10 &&
        team_list_get(test, 1) == 15 &&
        team_list_get(test, 2) == 20) {
        passed = 1;
    }

    free_team(test);
    return passed;
}

// Test: Retrieve player roster numbers
int unitTest4(int status) {
    int passed = 0;
    team_t* test = create_team();
    
    team_insert(test, 0, 99, "Wayne Kenpachi");
    team_insert(test, 1, 66, "Mario Toshiro");

    if (team_list_get(test, 0) == 99 && team_list_get(test, 1) == 66) {
        passed = 1;
    }

    free_team(test);
    return passed;
}

// Test: Remove players from different positions
int unitTest5(int status) {
    int passed = 0;
    team_t* test = create_team();
    
    team_insert(test, 0, 5, "Aizen");
    team_insert(test, 1, 10, "Ulquiorra");
    team_insert(test, 2, 15, "Grimmjaw");

    player_t* removed = team_list_remove(test, 1);
    free(removed->name);
    free(removed);

    if (team_list_get(test, 0) == 5 && team_list_get(test, 1) == 15) {
        passed = 1;
    }

    free_team(test);
    return passed;
}

// Test: Remove players until empty
int unitTest6(int status) {
    int passed = 0;
    team_t* test = create_team();
    
    team_insert(test, 0, 30, "YAMAMOTO");
    team_insert(test, 1, 40, "Shunsui");
    
    free(team_list_remove(test, 0)->name);
    free(team_list_remove(test, 0)->name);
    
    if (team_empty(test)) {
        passed = 1;
    }

    free_team(test);
    return passed;
}

// Test: Insert multiple players and verify order
int unitTest7(int status) {
    int passed = 0;
    team_t* test = create_team();
    
    team_insert(test, 0, 11, "Urahara");
    team_insert(test, 1, 22, "Mayuri");
    team_insert(test, 2, 33, "Soi Fon");
    team_insert(test, 3, 44, "Unohana");

    if (team_list_get(test, 0) == 11 &&
        team_list_get(test, 1) == 22 &&
        team_list_get(test, 2) == 33 &&
        team_list_get(test, 3) == 44) {
        passed = 1;
    }

    free_team(test);
    return passed;
}

// Test: Insert into an empty list
int unitTest8(int status) {
    int passed = 0;
    team_t* test = create_team();
    
    team_insert(test, 0, 77, "Renji");
    if (team_size(test) == 1 && team_list_get(test, 0) == 77) {
        passed = 1;
    }

    free_team(test);
    return passed;
}

// Test: Remove from an empty list
int unitTest9(int status) {
    int passed = 0;
    team_t* test = create_team();
    
    player_t* removed = team_list_remove(test, 0);
    if (removed == NULL) {
        passed = 1;
    }

    free_team(test);
    return passed;
}

// Array of test function pointers
int (*unitTests[])(int) = {
    unitTest0, unitTest1, unitTest2, unitTest3, unitTest4,
    unitTest5, unitTest7, unitTest8, unitTest9,
    NULL
};

// ====================================================
// ================== Program Entry ===================
// ====================================================
int main() {
    unsigned int testsPassed = 0;
    // List of Unit Tests to test your data structure
    int counter = 0;
    while (unitTests[counter] != NULL) {
        printf("========unitTest %d========\n", counter);
        if (1 == unitTests[counter](1)) {
            printf("passed test\n");
            testsPassed++;
        } else {
            printf("failed test, missing functionality, or incorrect test\n");
        }
        counter++;
    }

    printf("%d of %d tests passed\n", testsPassed, counter);

    return 0;
}
