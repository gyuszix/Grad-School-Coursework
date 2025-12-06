// You must submit this test file with your code implementation.
// include all tests that you used to test your binary search tree implementation
// Compile this assignment with: gcc -Wall -g bst_tests.c my_bst.c -o tests
// This is a great assignment to practice debugging.
// Run with: gdb ./tests --tui
// Then type 'start'
// Then type 'next' or 'n' and enter
// See the GDB debugging video for more information

#include <stdio.h>
#include <stdlib.h>

#include "my_bst.h"

// Write more tests here to test your implementation.
// We will use our own test suite (i.e. replacing this file)
// in order to test your implementation from my_bst.

// Testing allocation
int unitTest1()
{
    int result;
    tree_t *testBST = bst_create();
    if (testBST != NULL)
    {
        result = 1;
    }
    else
    {
        result = 0;
    }
    bst_free(testBST);
    return result;
}

// Add and find a node
int unitTest2()
{
    int result;
    tree_t *testBST = bst_create();
    bst_add(testBST, 78);
    result = bst_find(testBST, 78);
    bst_free(testBST);
    return result;
}

// Sums the nodes in a BST
int unitTest3()
{
    int result;
    tree_t *testBST = bst_create();
    bst_add(testBST, 5);
    result = bst_sum(testBST);
    bst_free(testBST);

    if (result == 5)
    {
        return 1;
    }
    return 0;
}

// Add multiple nodes and check sum
int unitTest4() {
    tree_t *testBST = bst_create();
    bst_add(testBST, 1);
    bst_add(testBST, 2);
    bst_add(testBST, 3);
    bst_add(testBST, 4);
    bst_add(testBST, 5);
    int sum = bst_sum(testBST);
    bst_free(testBST);
    return (sum == 15) ? 1 : 0;
}

// Add 100 nodes and check size
int unitTest5() {
    tree_t *testBST = bst_create();
    for (int i = 1; i <= 100; i++) {
        bst_add(testBST, i);
    }
    int size = bst_size(testBST);
    bst_free(testBST);
    return (size == 100) ? 1 : 0;
}

// Find a node not in the tree
int unitTest6() {
    tree_t *testBST = bst_create();
    bst_add(testBST, 10);
    bst_add(testBST, 20);
    bst_add(testBST, 30);
    int result = bst_find(testBST, 100); // should not find
    bst_free(testBST);
    return (result == 0) ? 1 : 0;
}

// Test empty tree sum should be zero
int unitTest7() {
    tree_t *testBST = bst_create();
    int sum = bst_sum(testBST);
    bst_free(testBST);
    return (sum == 0) ? 1 : 0;
}

// Add values in descending order and check size and search
int unitTest8() {
    tree_t *testBST = bst_create();
    for (int i = 10; i >= 1; i--) {
        bst_add(testBST, i);
    }
    int found = bst_find(testBST, 5);
    int size = bst_size(testBST);
    bst_free(testBST);
    return (found == 1 && size == 10) ? 1 : 0;
}

// Add duplicate values and check correct size
int unitTest9() {
    tree_t *testBST = bst_create();
    bst_add(testBST, 42);
    bst_add(testBST, 42); // duplicate, should not add
    int size = bst_size(testBST);
    bst_free(testBST);
    return (size == 1) ? 1 : 0;
}

// Add 1-100 and search for values and missing ones
int unitTest10() {
    tree_t *testBST = bst_create();
    for (int i = 1; i <= 100; i++) {
        bst_add(testBST, i);
    }
    int found_50 = bst_find(testBST, 50);
    int found_1 = bst_find(testBST, 1);
    int found_100 = bst_find(testBST, 100);
    int not_found = bst_find(testBST, 101);
    bst_free(testBST);
    return (found_50 && found_1 && found_100 && !not_found) ? 1 : 0;
}

// Add 50 nodes from 0-49 and check sum
int unitTest11() {
    tree_t *testBST = bst_create();
    int expected_sum = 0;
    for (int i = 0; i < 50; i++) {
        bst_add(testBST, i);
        expected_sum += i;
    }
    int sum = bst_sum(testBST);
    bst_free(testBST);
    return (sum == expected_sum) ? 1 : 0;
}

// Add 50 nodes from 49-0 and check sum (reverse order insertion)
int unitTest12() {
    tree_t *testBST = bst_create();
    int expected_sum = 0;
    for (int i = 49; i >= 0; i--) {
        bst_add(testBST, i);
        expected_sum += i;
    }
    int sum = bst_sum(testBST);
    bst_free(testBST);
    return (sum == expected_sum) ? 1 : 0;
}

// Add nodes to create a linked-list shaped (unbalanced) tree and test sum & size
int unitTest13() {
    tree_t *testBST = bst_create();
    int sum_expected = 0;
    for (int i = 1; i <= 10; i++) {
        bst_add(testBST, i);
        sum_expected += i;
    }
    int sum = bst_sum(testBST);
    int size = bst_size(testBST);
    bst_free(testBST);
    return (sum == sum_expected && size == 10) ? 1 : 0;
}

// Add high and low nodes to make it look like a V
int unitTest14() {
    tree_t *testBST = bst_create();
    int vals[] = {50, 25, 75, 10, 90, 5, 95};
    int sum_expected = 0;
    for (int i = 0; i < 7; i++) {
        bst_add(testBST, vals[i]);
        sum_expected += vals[i];
    }
    int sum = bst_sum(testBST);
    int found_90 = bst_find(testBST, 90);
    int not_found_100 = bst_find(testBST, 100);
    bst_free(testBST);
    return (sum == sum_expected && found_90 == 1 && not_found_100 == 0) ? 1 : 0;
}

// add stuff to make it a balanced tree instead of a skewed one 
int unitTest15() {
    tree_t *testBST = bst_create();
    int vals[] = {50, 30, 70, 20, 40, 60, 80, 10, 25, 35};
    int sum_expected = 0;
    for (int i = 0; i < 10; i++) {
        bst_add(testBST, vals[i]);
        sum_expected += vals[i];
    }
    int sum = bst_sum(testBST);
    int found_35 = bst_find(testBST, 35);
    int found_60 = bst_find(testBST, 60);
    bst_free(testBST);
    return (sum == sum_expected && found_35 && found_60) ? 1 : 0;
}

// // Pass a NULL tree to bst_find and bst_sum to test exit (you cannot unit test exit easily; placeholder test)
// int unitTest16() {
//     // We cannot catch exit(1) cleanly in a unit test without using signals or mocks.
//     // Just confirm that calling bst_size(NULL)LLM does not return normally:
//     // Uncomment the next line if you want to test manually (will exit program).
//     // bst_find(NULL, 5);
//     return 1; // placeholder pass
// }

// Add duplicate 3 times see what happens 
int unitTest17() {
    tree_t *testBST = bst_create();
    bst_add(testBST, 10);
    bst_add(testBST, 10); // duplicate
    bst_add(testBST, 10); // duplicate
    int size = bst_size(testBST);
    bst_free(testBST);
    return (size == 1) ? 1 : 0;
}

// single node asc tree and desc ord
int unitTest18() {
    tree_t *testBST = bst_create();
    bst_add(testBST, 42);
    bst_print(testBST, 0);
    bst_print(testBST, 1);
    bst_free(testBST);
    return 1;
}

//empty
int unitTest19() {
    bst_print(NULL, 0); 
    return 1; 
}

int unitTest20() {
    tree_t *testBST = bst_create();
    bst_add(testBST, 42);
    int duplicate_result = bst_add(testBST, 42); // should fail
    bst_free(testBST);
    return (duplicate_result == -1) ? 1 : 0;
}
//add large sequence and look for missing 
int unitTest21() {
    tree_t *testBST = bst_create();
    for (int i = 1; i <= 100; i++) {
        bst_add(testBST, i);
    }
    int result = bst_find(testBST, 200); // not found path should return 0
    bst_free(testBST);
    return (result == 0) ? 1 : 0;
}

int (*unitTests[])(int) = {
    unitTest1,
    unitTest2,
    unitTest3,
    unitTest4,
    unitTest5,
    unitTest6,
    unitTest7,
    unitTest8,
    unitTest9,
    unitTest10,
    unitTest11,
    unitTest12,
    unitTest13,
    unitTest14,
    unitTest15,
    //unitTest16,
    unitTest17,
    unitTest18,
    unitTest19,
    unitTest20,
    unitTest21,
    NULL};

// ====================================================
// ================== Program Entry ===================
// ====================================================
int main()
{

    unsigned int testsPassed = 0;
    // List of Unit Tests to test your data structure
    int counter = 0;
    while (unitTests[counter] != NULL)
    {
        printf("========unitTest %d========\n", counter);
        if (1 == unitTests[counter](1))
        {
            printf("passed test\n");
            testsPassed++;
        }
        else
        {
            printf("failed test, missing functionality, or incorrect test\n");
        }
        counter++;
    }

    printf("%d of %d tests passed\n", testsPassed, counter);

    return 0;
}
