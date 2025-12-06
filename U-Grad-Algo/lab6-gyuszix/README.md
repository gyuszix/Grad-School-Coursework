# Lab 3 - Sorting Faster

This is the starting readme for this assignment.  Please edit the following information by removing the "*edit me*" and replace it with appropriate information your assignment. If it is asking you a question, please provide a response.

- Name: Gyula Planky
- Github Account name: gyuszix

- How many hours did it take you to complete this assignment? 3

- Did you collaborate with any other students/TAs/Professors? If so, tell us who and in what capacity.
  - no

- Did you use any external resources? (Cite them below)
  - google.com for finding out how C works
  - CLRS book

## Logistics

For this assignment (and every assignment/lab), you must login into the servers through `your_khoury_name@login.khoury.northeastern.edu` to complete and test your work. 

## Important notes

* Your code **must compile and run** on the Khoury machines to earn credit. Make sure you test your programs on these machines, as this is where we grade your assignments.
* You must commit any additional files (if any) into your repository so we can test your code.
  * Points will be lost if you forget!
* Do not forget, once you have pushed your changes to your repo make sure that you **submit them to Gradescope before the assignment deadline!**

## Discussion questions

1. why is the array or subarray printed in each line is the size that it is?
You can discuss the following questions with your lab partner about your partition print: 
The size of the different arrays (inlcluding subs) depends on the range of elements being sorted in that recursive call, from index low to high. As QS recursively goes partitions the array the sub array gets smallers and smallers bc the elements are getting placed in the correct sorted posiitons, reducing the size of the problem by half each step of the way.

2. which element was used as the pivot in each pass?, and therefore
Always the last one of the current subarray. 
Elements less than or equal to the pivot go to the left (from p to q-1),
Elements greater than the pivot go to the right (from q+1 to r).
3. which elements have been swapped?
Elements smaller or equal to the pivot have been swapped. Once all the comparasions are done, the pivot itself is swapped into the correct position.
THe recursion stops when the subarray has one or no elements left (p >= r)
in which case the subarray is already sorted, no further swaps or recursive calls are made.

Your answer should explain this for each recursive call, and explain what the values or p, q, and r are when the base cases are reached, as well as what the output of the code is when the base case is reached. 


