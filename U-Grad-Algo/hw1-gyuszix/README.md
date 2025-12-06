[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/WaJog_bg)
HW1 - Guessing Game

This is the starting readme for this assignment. Please edit the following information by removing the "edit me" and replace it with appropriate information your assignment. If it is asking you a question, please provide a response. 

    Name:Gyula Planky 
    Github Account Name:gyuszix 
    How many hours did it take you to complete this assignment? 4
    Did you collaborate with any other students/TAs/Professors? no

    Did you use any external resources? (Cite them below)
       google.com for general questions on how to use C 
       I also used C programming absolute beginner's guide
Logistics

For this assignment (and every assignment/lab), you must login into the servers through your_khoury_name@login.khoury.northeastern.edu to complete and test your work. The reason is that this is a consistent architecture where your submission will be graded.

Important notes

    Your code must compile and run on the Khoury machines to earn credit. Make sure you test your programs on these machines, as this is where we grade your assignments.

## Thinking exercises to complete
1. In the worse case, how many guesses would it our guessing game take to get the right answer if we had no hints at all? Explain.

10 starting from 1 arriving at 10

2. In the worst case, how many guesses does it take to get the right number if we get a hint of "higher or lower" when guessing numbers 1-10 and guess intelligently (always picking in the middle of the remaining set of numbers)? Is there a mathematical expression that we could use to explain the relationship between the number of possible numbers to guess and the number of guesses required? 

4 10 or 1 would be worst case, in those cases we would have to half the remaining difference 3 times before the guesser can narrow it down. log2(n)

3. Which algorithm are we running here if we guess intelligently, using the higher and lower hints? Which algorithm are we running if we have no hints?
binary search 
brute force (lineral search) 
