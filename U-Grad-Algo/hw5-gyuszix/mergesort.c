#include <stdio.h>
#include <stdlib.h>
#include <time.h>

#ifndef EXPERIMENT
#define EXPERIMENT 0
#endif

/**
 * the merge function is responisble for combining two sorted arrays into one sorted array
 * with 4 params
 *      -the arr 
 *      -first element index
 *      -last element index
 *      -middle element index for splitting 
 * find size of subarrays
 * create temp arrays and copy elements into them
 * merge back into original array
 * remaining elements copy
 */
void merge(int arr[], int left, int mid, int right) {

    int sizeOfLeftArray = mid - left + 1; //mid should be included so +1
    int sizeOfRightArray = right - mid;

    int leftArray[sizeOfLeftArray];
    int rightArray[sizeOfRightArray];

    //make a copy of the left
    for (int i = 0; i < sizeOfLeftArray; i++) {
        leftArray[i] = arr[left + i];
    }

    //make a copy of the right
    for (int j = 0; j < sizeOfRightArray; j++) {
        rightArray[j] = arr[mid + 1 + j];
    }

    //these are for merging back to the original
    int leftIndex = 0;
    int rightIndex = 0;
    int mergeIndex = left; //this is for when merging back into the original 

    //making sure we are not out of bounds
    while (leftIndex < sizeOfLeftArray && rightIndex < sizeOfRightArray) {
        //compare the elements at the indeces at the two sub arrays
        if (leftArray[leftIndex] <= rightArray[rightIndex]) {
            arr[mergeIndex] = leftArray[leftIndex]; //copy the element form left back to the original array
            leftIndex++; //move index in left to the right
        } else {
            arr[mergeIndex] = rightArray[rightIndex];
            rightIndex++;
        }
        mergeIndex++;
    }

    // copy the remaining, since it's not possible that both array will
    // have remaining left, we don't have to compare
    while (leftIndex < sizeOfLeftArray) {
        arr[mergeIndex] = leftArray[leftIndex];
        leftIndex++;
        mergeIndex++;
    }
    while (rightIndex < sizeOfRightArray) {
        arr[mergeIndex] = rightArray[rightIndex];
        rightIndex++;
        mergeIndex++;
    }
}
/**
 * Should split arrays recursively and then merge using merge()
 * with 3 params
 *      -the arr 
 *      -first element index
 *      -last element index
 */
void mergeSort(int arr[], int left, int right) {
    //check the arr has at least 2 elements;
    if (left >= right) {
        return;
    }

    //get mid for calc
    int mid = (left + right) / 2;

    //sort the two halves
    mergeSort(arr, left, mid); //left
    mergeSort(arr, mid + 1, right); //right

    //merge the sorted arrs
    merge(arr, left, mid, right);
}
/**
 * print the elements of an arr
 * interesting point that arr[] is the same as int* arr
 */
void print_array(int arr[], int size) {
    for (unsigned int i = 0; i < size; i++) {
        printf("%d ", arr[i]); //print elements
    }
    printf("\n"); //newline
}



void sortIntegers(int arr[], int size) { mergeSort(arr, 0, size - 1); }

int main(int argc, char* argv[]) {
#if EXPERIMENT == 0
    // test data sets.of all same size
    int dataset1[] = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
    int dataset2[] = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1, 0};
    int dataset3[] = {0, 3, 2, 1, 4, 7, 6, 5, 8, 9, 10};
    int dataset4[] = {2, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};
    int dataset5[] = {100, 201, 52, 3223, 24, 55, 623, 75, 8523, -9, 150};
    int dataset6[] = {-1, 1, 2, -3, 4, 5, -6, 7, 8, -9, 10};

    int size = sizeof(dataset1) / sizeof(dataset1[0]);

    sortIntegers(dataset1, size);
    sortIntegers(dataset2, size);
    sortIntegers(dataset3, size);
    sortIntegers(dataset4, size);
    sortIntegers(dataset5, size);
    sortIntegers(dataset6, size);

    print_array(dataset1, size);
    print_array(dataset2, size);
    print_array(dataset3, size);
    print_array(dataset4, size);
    print_array(dataset5, size);
    print_array(dataset6, size);
#else

    if (argc != 2) {
        printf("One argument expected: ./mergesort 1000\n");
        return 1;
    }

    // Convert the argument of the program into an integer
    const int size = atoi(argv[1]);
    // Generate a random seed
    time_t t;
    srand((unsigned)time(&t));
    // Allocate memory
    int* random = (int*)malloc(sizeof(int) * size);

    // Populate our test data set
    for (int i = 0; i < size; i++) {
        // Generate random values from 0 to 99
        random[i] = rand() % size;
    }

    // You can uncomment if you'd like to see the size sorted
    // printf("Before the sort: ");
    // printIntArray(random, size);

    // Setup timers
    struct timespec begin, end;
    // Get the time before we start
    clock_gettime(CLOCK_MONOTONIC_RAW, &begin);
    // Perform the sort
    sortIntegers(random, size);
    // Get the time after we are done
    clock_gettime(CLOCK_MONOTONIC_RAW, &end);

    double time_taken = (end.tv_nsec - begin.tv_nsec) / 1000000000.0 +
                        (end.tv_sec - begin.tv_sec);
    printf("Total time = %f seconds\n", time_taken);

    // Confirm the sort worked
    // printf("After the sort: ");
    // printIntArray(random, size);

    // Free our random array
    free(random);
#endif

    return 0;
}
