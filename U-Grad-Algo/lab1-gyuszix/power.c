#include <stdio.h>

long power(int base, unsigned int n) {
    long result = 1;
    for (unsigned int i = 0; i < n; i++) {
        result *= base;
    }
    return result;
}

int main() {
    for (int i = 1; i <= 10; i++) {
        long result = power(2, i);
        printf("2 to the power of %d is: %ld\n", i, result);
    }
    return 0;
}

//good makefile stuff
