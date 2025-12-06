// VFS23S
// Include our header file for our my_bst.c
//

/**
 * I searched for more information on how to implement trees, I was havign a lot of trouble implementing them properly
 */
#include "my_bst.h"
#include <stdio.h>
#include <stdlib.h>

// Complete all the following functions
// Do not change the function signatures or the header file
// You may include helper functions as needed
// make sure to include your tests in bst_tests.c

// Creates a BST
// Returns a pointer to a newly created BST.
// The BST should be initialized with data on the heap.
// The BST fields should also be initialized to default values(i.e. size=0).
tree_t *bst_create() {
    tree_t *t = (tree_t*)malloc(sizeof(tree_t)); //allocate memory for int (4 bytes) pointer (8 bytes) and 4 padding so it always % 8 

    if (t == NULL) {return NULL;} //check if malloc was succesful 

    t->size = 0; //0 is the default size of a BT
    t->source = NULL; //we set it to NULL so no garbage data exists

     return t; 
}

// BST Empty
// Check if the BST is empty
// Returns 1 if true (The BST is completely empty)
// Returns 0 if false (the BST has at least one element)
// Return -1 if tree is NULL
int bst_empty(tree_t *t) {
    if (t == NULL ) {
        return -1;
    }

    if (t->size >= 1) {
        return 0;
    } else {
        return 1;
    }
}


//recursive function.
//I would like to point out that making it recursively was very tedious and a real pain
int insert_node_recurse(treenode_t *current, int item) {
    if (item < current->data) {
        if (current->leftChild == NULL) {
            treenode_t *new_node = (treenode_t *)malloc(sizeof(treenode_t)); //malloc for leaf
            if (new_node == NULL) { //check for failure
                return -1; 
            }
            new_node->data = item;
            new_node->leftChild = NULL;
            new_node->rightChild = NULL; 
            current->leftChild = new_node;
            return 1;
        } else {
            return insert_node_recurse(current->leftChild, item);
        }
    } else if (item > current->data) {
        if (current->rightChild == NULL) {
            treenode_t *new_node = (treenode_t *)malloc(sizeof(treenode_t)); //malloc for leaf
            if (new_node == NULL) {
                return -1;
            }
            new_node->data = item;
            new_node->leftChild = NULL;
            new_node->rightChild = NULL; 
            current->rightChild = new_node;
            return 1;
        } else {
            return insert_node_recurse(current->rightChild, item);
        }
    } else {
        return -1;
    }
}




// Adds a new node containing item to the BST
// The item is added in the correct position in the BST.
//  - If the data is less than the current node we traverse left
//  - otherwise we traverse right.
// The bst_function returns '1' upon success
//  - bst_add should increment the 'size' of our BST.
// Returns a -1 if the operation fails.
//      (i.e. the memory allocation for a new node failed).
// Your implementation should should run in O(log(n)) time.
//  - A recursive implementation is required.
int bst_add(tree_t *t, int item) {

    if(t == NULL) {
        return -1;
    }

    if (t->source == NULL) { //if there is no root 
        treenode_t *new_node = (treenode_t *)malloc(sizeof(treenode_t)); // allocating memory for a newnode 
        if (new_node == NULL) //check malloc failure
            return -1; 
        
        new_node->data = item;
        new_node->leftChild = NULL;
        new_node->rightChild = NULL; 
        
        t->source = new_node; //new root
        t->size++; //size will grow
        return 1;
    } else { //if the source isn't NULL
        int result = insert_node_recurse(t->source, item); //return if insert was a sucess
        if (result == 1 ) {
            t->size++; //keep tracking of our size 
        }
        return result; //can 1 or -1
    }
 }

 /**
  * Helper function I use
  * go down on one path, DFS style, print numbers accordingly, backtrack and print the rest
  * should work for both asc and desc
  */
 void print_asc_or_desc(treenode_t *node, int order) {
    if (node == NULL) {
        return;
    }

    if (order == 0) { //asc order
        print_asc_or_desc(node->leftChild, 0);
        printf("%d ", node->data);
        print_asc_or_desc(node->rightChild, 0);
    } else { //desc order
        print_asc_or_desc(node->rightChild, !0);
        printf("%d ", node->data);
        print_asc_or_desc(node->leftChild, !0);
    }
 }
// Prints the tree in ascending order if order = 0, otherwise prints in
// descending order. For NULL tree (i.e., when t == NULL) -- print "(NULL)". It
// should run in O(n) time. A recursive implementation is required.
void bst_print(tree_t *t, int order) {
    if (t == NULL) {
        printf("(NULL)");
        return;
    }

    print_asc_or_desc(t->source, order);
    printf("\n");
}


/**
 * I am still not digging this way of working through problems 
 */
int sum_left_right(treenode_t *node) {
    if (node == NULL) {
        return 0;
    }
    return node->data + sum_left_right(node->leftChild) + sum_left_right(node->rightChild);
}
// Returns the sum of all the nodes in the bst.
// exits the program for a NULL tree.
// It should run in O(n) time.
// A recursive implementation is required.
int bst_sum(tree_t *t) {
    if (t == NULL) {
        exit(1); //assuming that's what you want here 
    }
    return sum_left_right(t->source);
}

int is_found(treenode_t *node, int value) {
    int found_flag = 0;
    if (node == NULL) {
        return found_flag;
    }

    if (node->data == value) {
        found_flag = 1;
        return found_flag;
    } else if (value < node ->data) {
        return is_found(node->leftChild, value);
    } else {
        return is_found(node->rightChild, value);
    }

    return found_flag;
}

// Returns 1 if value is found in the tree, 0 otherwise.
// For NULL tree it exists the program.
// It should run in O(log(n)) time.
int bst_find(tree_t *t, int value) {
    if (t == NULL) {
        exit(1);
    }

    return is_found(t->source, value);
}

// Returns the size of the BST
// A BST that is NULL exits the program.
// (i.e. A NULL BST cannot return the size)
unsigned int bst_size(tree_t *t) {
    if (t == NULL) {
        exit(1);
    }
    return t->size;
}

/**
 * helper func for freeing first the left children recursively then the right until we run out
 */
void free_nodes(treenode_t *node) {
    if (node == NULL) {
        return;
    }

    free_nodes(node->leftChild);
    free_nodes(node->rightChild);
    free(node);
}
// Free BST
// Removes a BST and ALL of its elements from memory.
// This should be called before the program terminates.
void bst_free(tree_t *t) {
    if (t == NULL) {
        return;
    }

    free_nodes(t->source); //free recursively all the crap 
    free(t); //final freeing of the struct
}
