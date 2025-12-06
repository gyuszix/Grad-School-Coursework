[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/H5ND6p2U)
# Homework 02

- Name: Gyula Planky
- Github Account name gyuszix
- Description: insertion sorting expr
- How many hours did it take you to complete this assignment? 2 
- Did you collaborate with any other students/TAs/Professors? If so, tell us who and in what capacity.
	-no
- Did you use any external resources? (Cite them below)
  - chat gpt for understanding better how sorting works
  - I also used the website the prof shared for visualizing 

## Discussion Questions

1. Assume that an array [0, 1, 2, 3, 4, 5] is passed in to your insertion sort. What is the big O of your implementation of insertion sort when sorting this array? If n is the total number of elements in the array, how many operations does it take to sort each number, in terms of n?
-Since the array is already sorted the insertion sort is going to be O(n) time comp. N number of operations 
2. Assume that an array [5, 4, 3, 2, 1, 0] is passed in to your insertion sort. What is the big O of your implementation of insertion sort when sorting this array? If n is the total number of elements, how many operations does it take to sort each number, in terms of n?
Since the array is in reverse sort order it's going to be O(n^2) time comp. N^2 number of operations 
3. Compare your implementations of bubble sort, selection sort, and insertion sort on the arrays [0, 1, 2, 3, 4, 5] and [5, 4, 3, 2, 1, 0]. What are the big Os of your implementation of bubble and selection sorts when sorting these arrays? If n is the total number of elements in the array, how many operations does it take to sort each number, in terms of n, for both of these sorts?
Sorting Algorithm	Best Case	Worst Case	Notes
Bubble 			O(n)		O(n^2)		best use for nearly sorted
Selection 		O(n^2)		O(n^2)		always gives O(n^2)
Insertion 		O(n)		O(n^2)		best use nearly sorted arrays

4. Which of these three quadratic sorts do you think is the best? Why do you think so, and under what conditions is it the best? Are there any conditions where the other sorts are better? List one reason or one siutation when you might use each sort.
I think like all algos they are really good for certain situations and really bad for others. If we have information about the state of the arrays, like they are nearly sorted or very small we can pick one over the other. If we don't know anything insertion sort might be best bc it has fewer swaps, but you could also make similar arguments about the other two. So the asnwer is: it depends. 
## Important notes

For this assignment (and every assignment/lab), you must login into the servers through `your_khoury_name@login.khoury.northeastern.edu` to complete and test your work. 

* Your code **must compile and run** on the Khoury machines to earn credit. Make sure you test your programs on these machines, as this is where we grade your assignments.
* You must commit any additional files(if any) into your repository so we can test your code.
  * Points will be lost if you forget!
* Do not forget, once you have pushed your changes to your repo make sure that you **submit them to Gradescope before the assignment deadline!**

