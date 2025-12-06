// This is a great lab to practice debugging.
// The Makefile already has the -g flag, so you can use gdb to debug.
// See the debugging tutorial on Piazza / Canvas for more information.
#include <stdio.h>
#include <stdlib.h>
#include "dfs.h"

// Depth-First Tree Traversal
// Make sure to print out each node you visit, and only print it out once!
// **Hint** Think recursively
void dfs(TreeNode_t* start) {
    if (start == NULL) {
        return; //if S is empty 
    }
    
    //visit parent as per pre order 
    printf("%c\n", start->letter);

    //starting with left we loop through all children
    dfs(start->lChild);

    //after left we loop through right children
    dfs(start->rChild);
}

// free function
void freeTree(TreeNode_t* start) {
    if (start == NULL) {
        return;
    }
    
    //free left first
    freeTree(start->lChild);

    //free right
    freeTree(start->rChild);

    //free current node
    free(start);
}
