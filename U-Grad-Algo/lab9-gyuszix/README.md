[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/qVIh27j0)
# Lab 9 - Matrix

This is the starting readme for this assignment.  Please edit the following information by removing the "*edit me*" and replace it with appropriate information your assignment. If it is asking you a question, please provide a response.

- Name: *Gyula Planky*

- Description: This is lab 9 for 6008

- How many hours did it take you to complete this assignment? 1

- Did you collaborate with any other students/TAs/Professors? If so, tell us who and in what capacity.
  - the two TAs in class 

- Did you use any external resources? (Cite them below)
  - i googled stuff to understand matrix implementation in C better


- (Optional) What was your favorite part of the assignment? Learning about how C manages stuff

  - *edit me*

- (Optional) How would you improve the assignment? 
  - Make it clear that a flattened 1d matrix is far from ubiquitous 

## Logistics

For this assignment (and every assignment/lab), you must login into the servers through `your_khoury_name@login.khoury.neu.edu` to complete and test your work. The reason is the examples I will provide below are compiled strictly for our machines architecture, and this is a consistent architecture where your submission will be graded.

## Important notes

* Your code **must compile and run** on the Khoury machines to earn credit. Make sure you test your programs on these machines, as this is where we grade your assignments.
* You must commit any additional files (if any) into your repository so we can test your code.
  * Points will be lost if you forget!
* Do not forget, once you have pushed your changes to your repo make sure that you **submit them to Gradescope before the assignment deadline!**

## Discussion Exercises.

1. We have focused primarily on time complexity in this course, but when choosing data structures, space complexity is often as important of a constraint. Given an adjacency matrix, what is the 'space complexity' in Big-O. That is, given n nodes, how much space (i.e. memory) would I need to represent all of the relationships given. Explain your response.

An adjecancy matrix will have a space complexity of O(n^2) since store every possible edges regardless if they are zero or not.



2. Will it ever make sense for ROWS != COLUMNS in an adjacency matrix? That is, if we want to be able to model relationships between every node in a graph, must rows always equal the number of columns in an adjacency matrix? Explain why or why not.
Hm perhaps if we are sure that some of them have no way of being connected by eah other. Say they were seperate components.


3. Explain the difference between the method we've used in adjacencymatrix.c and the method to dynamically allocate a 2D array that you chose in Part 3. Describe the method you've chosen for malloc'ing a 2D array, and why it is necessary. 
So the biggest difference is that here it is one dimensional, that is a single continous string of numbers representing our data. This makes it harder to visualize but in C this design choice makes implementation a lot simpler. No need to malloc for pointers that point to sub arrays. That was necesarry since C is made to be very bare bones and you have to build everything yourself. 
