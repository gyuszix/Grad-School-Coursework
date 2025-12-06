// Note: This is not an exhaustive test suite, but gives you the idea
//       of some tests you might want to create.
//       Adding more tests and slowly making them more and more complicated
//       as you develop your library is recommended.
//
// Compile this assignment with: gcc -g -Wall queue_test.c -o queue_test
//
// Run with: ./queue_test
//
// This is a way to test your code.
//
// Include parts of the C Standard Library
// These have been written by some other really
// smart engineers.
#include <stdio.h>  // For IO operations
#include <stdlib.h> // for malloc/free

// Our library that we have written.
// Also, by a really smart engineer!
#include "myqueue.h"
// Note that we are locating this file
// within the same directory, so we use quotations
// and provide the path to this file which is within
// our current directory.


// A sample test of your program
// You can add as many unit tests as you like
// We will be adding our own to test your program.

// Tests that a new queue was created and the capacity
// was properly set.
int unitTest1(int status){
    int passed = 0;
    queue_t* testq = create_queue(30);
    if(30==testq->capacity){
        passed = 1;
    }
    free_queue(testq);
    
    return passed;
}

// Tests adding multiple items to a queue
int unitTest2(int status){
    int passed = 0;

    queue_t* testq = create_queue(10);
    queue_enqueue(testq,1);
    queue_enqueue(testq,2);
    queue_enqueue(testq,3);
    queue_enqueue(testq,4);
    queue_enqueue(testq,5);
    queue_enqueue(testq,6);
    queue_enqueue(testq,7);
    queue_enqueue(testq,8);
    queue_enqueue(testq,9);
    queue_enqueue(testq,10);
    if(10==queue_size(testq)){
        passed = 1;
    }

    free_queue(testq);

    return passed;
}

// Tests enqueing and dequeing
int unitTest3(int status){
    int passed = 0;

    queue_t* testq = create_queue(32);
    int i =0;
    for(i=0; i < 32; i++){
        queue_enqueue(testq,1);
    }
    for(i=0; i < 32; i++){
        queue_dequeue(testq);
    }
    
    if(0==queue_size(testq)){
        passed =1;
    }

    free_queue(testq);

    return passed;
}

// Tests enqueing and dequeing multiple times
int unitTest4(int status){
    int passed = 0;
    
    queue_t* testq = create_queue(32);
    int i =0;
    for(i=0; i < 32; i++){
        queue_enqueue(testq,1);
    }
    for(i=0; i < 32; i++){
        queue_dequeue(testq);
    }
    for(i=0; i < 32; i++){
        queue_enqueue(testq,1);
    }
    for(i=0; i < 32; i++){
        queue_dequeue(testq);
    }
    
    if(0==queue_size(testq)){
        passed =1;
    }
    
    free_queue(testq);

    return passed;
}

int unitTest5(int status){
    int passed = 0;

    queue_t* testq = create_queue(1);
    queue_enqueue(testq,1);
    if(1==queue_full(testq)){
        passed = 1;
    }else{
	    free_queue(testq);
	return 0;
    }
    
    queue_dequeue(testq);
    if(0==queue_full(testq)){
        passed = 1;
    }else{
        passed = 0;
    }
    
    free_queue(testq);

    return passed;
}
//check login for enqueueing
int unitTest6(int status){
    int passed = 0;
    queue_t* testq = create_queue(3);

    queue_enqueue(testq, 10);
    queue_enqueue(testq, 20);
    queue_enqueue(testq, 30);

    // Try enqueueing when full (should return -1)
    if(queue_enqueue(testq, 40) == -1 && queue_full(testq) == 1) {
        passed = 1;
    }

    free_queue(testq);

    return passed;
}
//check if the program will terminate if dequeueing something that is empty
int unitTest7(int status){
    queue_t* testq = create_queue(3); // Create queue but don't enqueue anything

    printf("Expecting program to exit when dequeuing from an empty queue...\n");

    queue_dequeue(testq); // Should call exit(1) and terminate the program

    // If the program reaches this line, exit(1) did not work, meaning the test failed.
    printf("Test failed: queue_dequeue() did not terminate the program.\n");
    return 0;
}

// testing if it goes back to the beginning depending on the capacity
int unitTest8(int status){
    int passed = 0;
    queue_t* testq = create_queue(3);

    queue_enqueue(testq, 1);
    queue_enqueue(testq, 2);
    queue_enqueue(testq, 3);

    queue_dequeue(testq); // Remove 1
    queue_enqueue(testq, 4); // Should wrap around to index 0

    if (testq->data[testq->back - 1] == 4) {
        passed = 1;
    }

    free_queue(testq);
    return passed;
}

int memoryLeakTest1(int status) {
    queue_t* testq = create_queue(10);

    for (int i = 0; i < 10; i++) {
        queue_enqueue(testq, i);
    }
    for (int i = 0; i < 10; i++) {
        queue_dequeue(testq);
    }

    free_queue(testq); // Should properly free all allocated memory

    printf("Tested enqueue, dequeue, and free. Run with valgrind to check for leaks.\n");
    return 1;
}

int memoryLeakTest2(int status) {
    queue_t* testq = create_queue(100); // Allocate memory
    free_queue(testq); // Should properly free memory

    printf("Tested creating and freeing queue. Run with valgrind to check for leaks.\n");
    return 1; // Passes if it doesn’t crash
}




// TODO: Add more tests here
int (*unitTests[])(int)={
    unitTest1,
    unitTest2,
    unitTest3,
    unitTest4,
    unitTest5,
    unitTest6,
    //unitTest7, i had to remove this because it calls(1)
    unitTest8,
    memoryLeakTest1,
    memoryLeakTest2,
    NULL
};


// ====================================================
// ================== Program Entry ===================
// ====================================================
int main(){
    unsigned int testsPassed = 0;
    // List of Unit Tests to test your data structure
    int counter =0;
    while(unitTests[counter]!=NULL){
	printf("========unitTest %d========\n",counter);
        if(1==unitTests[counter](1)){
		printf("passed test\n");
		testsPassed++;	
	}else{
		printf("failed test, missing functionality, or incorrect test\n");
	}
        counter++;
    }

    printf("%d of %d tests passed\n",testsPassed,counter);

    return 0;
}
