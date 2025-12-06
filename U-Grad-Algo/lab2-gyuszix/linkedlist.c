// Modify this file
// compile with: gcc -Wall linkedlist.c -o linkedlist


#include <stdio.h>
#include <stdlib.h> // contains the functions free/malloc

// Use the given struct for the linked list
/**
*typedef makes so we can just call node_t after this we don't have to type struct node 
*years and numWins are  members (fields in java)
*sruct node* is a pointer pointing to the next vector (link) 
*/
typedef struct node {
    int years;
    int numWins;
    struct node* next;
} node_t;

// Function to create a linked list from arrays
/**
*This function creates a linked list from two arrays defined in main 
*Return type is node_t, the return value is the pointer to the head of the linked list
*It has to be a pointer a copy so we can allocate memory, we can modify it or the other nodes 
*Parameters are also pointers pointing to the first element of the arrays scores and years and the length of the two
*Allocate memory for the head address based on the size of the struct which in this example is 4 + 4 + 8 bytes 
*This took a bit of mental juggling but basically the way i understand it, head is a pointer to node_t struct 
*we allocate memory on the heap of exactly size node_t struct (16 bytes) which we cast bc it is type void pointer
*Which cannot be read by c so we cast it to pointer type node_t
*
*With !head we catch if the allocation happened 
*return anything but 0 is bad
*
*next we assign the head with the values in the array
*since we used the typedef we can use ->
*since there we are only making the head the next is going to be null
*
*Next we create the current pointer which initially points to the head
*We iterate through the length (9) of our arrays and malloc the size of node_t on the heap 
*If we fail we return NULL?????
*Then we allocate the elements from the array to the nodes, we make next point to the newNode
*Finally we make current the newNode
*We return head to maintain access to linked_list.
*Since the create list function terminates, everything on the stack is deleted, that's why we need a pointer that points to the head which will allow us to iterate over the heap memory 
*/
node_t* create_list(int* scores, int* years, int length) {
    if (length <= 0) return NULL; // 

    node_t* head = NULL;

    // Iterate through the arrays to create nodes
    for (int i = 0; i < length; i++) {
        node_t* newNode = malloc(sizeof(node_t));
        if (newNode == NULL) {
            perror("Failed");
            exit(EXIT_FAILURE);
        }

        // Assign data to the new node
        newNode->years = years[i];
        newNode->numWins = scores[i];

        // Insert the new node at the head of the list
        newNode->next = head;
        head = newNode;
    }

    return head;
}


// Function to print the linked list using the iterator pattern
/**
*Initialize the type node_t iterator pointer pointing to the struct ( head node)
*We check that the struct is not null 
*We print the years and wins 
*we move to the next node until the the next node is NUll
*/
void print_list(node_t* list) {
    node_t* iterator = list; // Start with the head node
    while (iterator != NULL) {
        printf("%d, %d wins\n", iterator->years, iterator->numWins);
        iterator = iterator->next; // Move to the next node
    }
}

// Function to free the linked list using the iterator pattern
/**
*return type void, parameter is list again
*we make a type node_t pointer to the struct, head first
*same logic while the iterator is not null we iterate through the linked list and free the nodes one by one starting at the head 
*We then make next point to the members(fields) of the next node(years, scores next) but we store it on the stack
*this way after we freed the memory on the heap we still get to access the next node
*next we free the iterator which is a bit of misnomer since what we are actually freeing is the node that the iterator variable which is stored on the stack is actually pointing to
*we make the iterator next
*/
void free_list(node_t* list) {
    node_t* iterator = list;
    while (iterator != NULL) {
        node_t* next = iterator->next; // Store the next node
        free(iterator);               // Free the current node
        iterator = next;              // Move to the next node
    }
}
/**
*this part was given 
*/
int main() {
    // Data for the Blue Jays
    int wins[] = {83, 93, 89, 76, 73, 67, 32, 91, 92};
    int years[] = {2014, 2015, 2016, 2017, 2018, 2019, 2020, 2021, 2022};

    // Create the linked list
    node_t* blueJays_stats = create_list(wins, years, 9);

    // Print the linked list
    print_list(blueJays_stats);

    // Free the linked list
    free_list(blueJays_stats);

    return 0;
}

