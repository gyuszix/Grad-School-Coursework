#include <stdio.h>
#include <stdlib.h>
#include <time.h>

#define NUM_OF_ROUNDS 5 //preset constant
#define MIN_NUM 1 //preset constant
#define MAX_NUM 10 //preset constant


/**
 * Play guessing game
 * This function generates a random number from 1-10 and makes the user guess
 * The expectation is that the user will not try to break the code on purpose so
 * There are no exceptions and error catching mechanisms
 * It also provides a hint if the guess should be lower or higher
 * @return the int how many guesses have been during the game
 */
int guessing_game() {
    int random_number = (rand() % MAX_NUM) + MIN_NUM;
    int user_input;
    int guesses_this_turn = 0;

    printf("\n");
    printf("I though of a number between %d & %d\nWhat is it?\n",MIN_NUM, MAX_NUM);

    while (1) { //I kind of like this, no boolean value in C lol
        scanf("%d", &user_input);
        guesses_this_turn++;
        if (user_input < random_number) {
            printf("Higher\n");
        }
        else if (user_input > random_number) {
            printf("Lower\n");
        }
        else {
            printf("You got it, the number was: %d, it took %d guess[es]\n",random_number, guesses_this_turn);
            break;
        }
    }
    return guesses_this_turn;
}

/** This is the main of the code
 * There is a random seed based on time so the random int is more random
 * There are two loops here the first one will fill the array with the number of guesses from each turn
 * The second will add them up to get the summary int
 *
 * @return zero, I left this in there since I read that it's usually there in C
 */
int main() {
    int num_of_guesses_array[NUM_OF_ROUNDS];
    int summary_guesses = 0;

    srand(time(NULL));

    for (int i = 0; i < NUM_OF_ROUNDS; i++) {
        num_of_guesses_array[i] = guessing_game();
    }
    for (int i = 0; i < NUM_OF_ROUNDS; i++) {
        summary_guesses += num_of_guesses_array[i];
    }
    printf("\nYOU WIN\n");
    printf("Congrats, Number of guesses in total: %d\n", summary_guesses);
    return 0;
}
