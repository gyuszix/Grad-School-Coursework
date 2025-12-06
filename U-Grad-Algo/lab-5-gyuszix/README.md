[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/aIugcOQX)
# Lab 2 - Sorting

This is the starting readme for this assignment.  Please edit the following information by removing the "*edit me*" and replace it with appropriate information your assignment. If it is asking you a question, please provide a response.

- Name: Gyula Planky
- Github Account name: gyuszix
- Description: This is lab 5 which aims to implement three seperate kind of sorts including bubblesort, selection sort and the csort is already given.


- How many hours did it take you to complete this assignment? 3

- Did you collaborate with any other students/TAs/Professors? If so, tell us who and in what capacity.
	-no

- Did you use any external resources? (Cite them below)
 	-chat gpt for understanding the git better, and the website the prof gave us for visualizing the different algos
- **Shareable link to experiment data: *edit me***

## Logistics

For this assignment (and every assignment/lab), you must login into the servers through `your_khoury_name@login.khoury.northeastern.edu` to complete and test your work. 

## Important notes

* Your code **must compile and run** on the Khoury machines to earn credit. Make sure you test your programs on these machines, as this is where we grade your assignments.
* You must commit any additional files (if any) into your repository so we can test your code.
  * Points will be lost if you forget!
* Do not forget, once you have pushed your changes to your repo make sure that you **submit them to Gradescope before the assignment deadline!**

## Discussion questions to answer


1. Explain what you think the worst-case big O complexity and the best-case big O complexity of bubble sort is as implemented in our code. Give reasons for why you think that is the big O complexity for each case.
-Worst case would be to O(n^2) if we had to iterate through every one and swap every one of those inspected, best case would be just n going through the list but not swapping.
2. 2. Is there a more efficient way to write bubble sort that changes the performance in the best case? If so, describe (in general terms, we don't need the exact C code) how that implementation of bubble sort would be different.
 -Yes, we could terminate if we haven't made any changes in that iteration instead of terminating after going through all of it. THis is what i did in my code. 
3. Explain what you think the worst-case big O complexity and the best-case big O complexity of selection sort is as you've implemented it. Why do you think that
?
-worst case is again O(n^2) because it says you'd have to iterate through the whole list and make the number of swaps equal to the number of elements. example would be if it was in reverse order. 
-best case would be O(n) if no swaps were required since it was already sorted and we would just fill up the array one by.
4. Does selection sort require any additional storage (i.e. did you have to allocate any extra memory to perform the sort?) beyond the original array?
not in my code but i guess you could use another space if you wanted to. Like another empty array. 
5. Explain what you think big O complexity of sorting algorithm that is built into the C libraries is. Why do you think that? Do a little bit of research to try to answer this one - it's a preview of the faster sorts we'll see soon. 
O(n log n) is the time complexity of quick sort which is the built in C. it's n log n because you recursively go through the elements and make smaller and smaller left pivot and right until you have gone through the whole list at which point the array will be sorted. Time complexity on average will be O(n log n) space will be log n.
Consideration is while choosing the pivot we should choose the median of three pivots, low high and middle
Example:
7 3 5 1 4 
choose the median of first last and middle which is 5
5 becomes pivot, we place left or right based on 5 
3 4 1 5 7
recursively quicksort left partition
find median : 3: 
1 3 4
5 7 is good 
so 
1 3 4 5 7
