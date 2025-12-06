// compile this file with gcc -Wall main.c my_hashmap.c -o main
#include <stdio.h>
#include "my_hashmap.h"

int unitTest1() {
    // Create our hashmap
    hashmap_t* myStocks = hashmap_create(5);
    // Insert a first key/value pair
    hashmap_insert(myStocks, "RY", 93);
    // Does hashmap contain key?
    printf("RY was added should be 1: %d\n", hashmap_hasKey(myStocks, "RY"));
    // Print out the keys
    hashmap_printKeys(myStocks);
    // Retrieve RYs value
    printf("RY's value is %d\n", hashmap_getValue(myStocks, "RY"));
    // Remove a key
    hashmap_removeKey(myStocks, "RY");
    // Does hashmap contain key?
    printf("have you implemented hashmap_removeKey?\n");
    printf("RY was removed should be 0: %d\n", hashmap_hasKey(myStocks, "RY"));
    // Finally terminate our hashmap
    hashmap_delete(myStocks);
    return 1;
}

int unitTest2() {
    // Create our hashmap
    hashmap_t* myStocks = hashmap_create(5);
    // Insert a first key/value pair
    hashmap_insert(myStocks, "RY", 93);
    hashmap_insert(myStocks, "TD", 80);
    hashmap_insert(myStocks, "CNR", 154);
    hashmap_insert(myStocks, "ENB", 38);
    hashmap_insert(myStocks, "SHOP", 62);
    hashmap_insert(myStocks, "CP", 76);
    hashmap_insert(myStocks, "CNQ", 75);
    hashmap_insert(myStocks, "BMO", 116);
    hashmap_insert(myStocks, "BNS", 66);
    hashmap_insert(myStocks, "TRI", 112);
    // Print the keys
    hashmap_printKeys(myStocks);
    // Finally terminate our hashmap
    hashmap_delete(myStocks);
    return 1;
}

int unitTest4() {
    printf("============ unitTest4() - Insert Large Data Set ================\n");

    // Create a hashmap with 10 buckets
    hashmap_t* gotei13 = hashmap_create(10);

    // Insert many elements
    for (int i = 0; i < 50; i++) {
        char key[15];
        snprintf(key, sizeof(key), "Zanpakuto%d", i); // Generates "Zanpakuto0", "Zanpakuto1", ..., "Zanpakuto49"
        hashmap_insert(gotei13, key, i * 10);
    }

    // Ensure a few keys exist
    printf("Checking if 'Zanpakuto25' exists (should be 1): %d\n", hashmap_hasKey(gotei13, "Zanpakuto25"));
    printf("Checking if 'Zanpakuto49' exists (should be 1): %d\n", hashmap_hasKey(gotei13, "Zanpakuto49"));
    printf("Checking if 'Hollow1' exists (should be 0): %d\n", hashmap_hasKey(gotei13, "Hollow1"));

    // Cleanup
    hashmap_delete(gotei13);
    return 1;
}

int unitTest5() {
    printf("============ unitTest5() - Collision Handling ================\n");

    // Create a hashmap with a small number of buckets to force collisions
    hashmap_t* soulSociety = hashmap_create(3);

    // Insert keys that might hash to the same bucket
    hashmap_insert(soulSociety, "Ichigo", 99);
    hashmap_insert(soulSociety, "Urahara", 100);
    hashmap_insert(soulSociety, "Yoruichi", 95);

    // Check if all keys are retrievable despite possible collisions
    printf("Checking 'Ichigo' value (should be 99): %d\n", hashmap_getValue(soulSociety, "Ichigo"));
    printf("Checking 'Urahara' value (should be 100): %d\n", hashmap_getValue(soulSociety, "Urahara"));
    printf("Checking 'Yoruichi' value (should be 95): %d\n", hashmap_getValue(soulSociety, "Yoruichi"));

    // Cleanup
    hashmap_delete(soulSociety);
    return 1;
}

int unitTest6() {
    printf("============ unitTest6() - Stress Test with Removals ================\n");

    // Create hashmap
    hashmap_t* huecoMundo = hashmap_create(7);

    // Insert keys
    hashmap_insert(huecoMundo, "Aizen", 500);
    hashmap_insert(huecoMundo, "Ulquiorra", 400);
    hashmap_insert(huecoMundo, "Grimmjow", 300);
    hashmap_insert(huecoMundo, "Nnoitra", 350);

    // Remove some keys
    hashmap_removeKey(huecoMundo, "Ulquiorra");
    hashmap_removeKey(huecoMundo, "Aizen");

    // Check if they were removed
    printf("Checking if 'Ulquiorra' exists (should be 0): %d\n", hashmap_hasKey(huecoMundo, "Ulquiorra"));
    printf("Checking if 'Aizen' exists (should be 0): %d\n", hashmap_hasKey(huecoMundo, "Aizen"));

    // Ensure other keys still exist
    printf("Checking if 'Grimmjow' exists (should be 1): %d\n", hashmap_hasKey(huecoMundo, "Grimmjow"));
    printf("Checking if 'Nnoitra' exists (should be 1): %d\n", hashmap_hasKey(huecoMundo, "Nnoitra"));

    // Cleanup
    hashmap_delete(huecoMundo);
    return 1;
}



int main() {

    printf("============ unitTest1() ================\n");
    unitTest1();
    printf("============ unitTest2() ================\n");
    unitTest2();
    printf("============ unitTest4() ================\n");
    unitTest4();
    printf("============ unitTest5() ================\n");
    unitTest5();
    printf("============ unitTest6() ================\n");
    unitTest6();

    return 0;
}
