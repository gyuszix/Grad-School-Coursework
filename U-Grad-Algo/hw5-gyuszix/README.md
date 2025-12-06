[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/lwulv4zn)
# HW 5 - MergeSort

This is the starting readme for this assignment.  Please edit the following information by removing the "*edit me*" and replace it with appropriate information your assignment. If it is asking you a question, please provide a response.

- Name: Gyula Planky
- Github Account name: gyuszix

- How many hours did it take you to complete this assignment? 5

- Did you collaborate with any other students/TAs/Professors? If so, tell us who and in what capacity.
  - no

- Did you use any external resources? (Cite them below)
  - Chat gpt for asking questions how exactly the mergesort works and how does it compare to quicksort as was still hazy on that
  - https://en.wikipedia.org/wiki/John_von_Neumann
  - https://visualgo.net/en/sorting
  -i also used chat gpt to format my responses for the markdown part since I have never even heard of markdown before. 

## Written Exercises
Write your answers to the questions posed in part 4 of the assignment.
# HW 5 - MergeSort

## Written Exercises

### Question 1: Mergesort Implementation Details

That approach would be more memory-efficient since a single temporary array could be passed into both `mergeSort()` and `merge()` functions and reused for each merge operation.

**Pros:**
- Better memory efficiency since fewer arrays would need to be used.
- Improved performance due to less memory allocation and deallocation.
- More robust, making it less likely to run into issues with large arrays.

**Cons:**
- Added complexity in the implementation.
- Potential for overwriting elements of the array accidentally.

---

### Question 2: Python Quicksort Space Usage

**a.** In terms of **n**, in one call to quicksort, the code iterates over **n - 1** elements. In total, it performs approximately **2(n - 1)** iterations, which results in a time complexity of **O(n)**.

**b.** Each call creates two new lists. Both lists together use **O(n)** additional space, as they store up to **n - 1** elements combined. These lists are created using list comprehensions within the function.

**c.** Across all recursive calls:
- Best case (balanced partitions): The total space usage is **O(n log n)** due to efficient partitioning.
- Worst case (unbalanced partitions): The total space usage is **O(n²)** because of deep recursion and the creation of new lists at each level.

---

### Question 3: Mergesort Worst Case

A reverse-sorted array that would trigger the worst-case scenario for mergesort:

```
{12, 11, 10, 9, 8, 7, 6, 5, 4, 3, 2, 1}
```

This array requires the maximum number of operations, including comparisons and copies, because every element must be rearranged during the merge process. Despite the increased operations, the time complexity remains **O(n log n)**, as merge sort always divides and merges the array in the same way, regardless of the input order. Thanks to my man Neumann Janos (his actual name) who for some reason wasn't included in the movie Oppenheimer even though his contributions were significant

## Logistics

For this assignment (and every assignment/lab), you must login into the servers through `your_khoury_name@login.khoury.northeastern.edu` to complete and test your work. 

## Important notes

* Your code **must compile and run** on the Khoury machines to earn credit. Make sure you test your programs on these machines, as this is where we grade your assignments.
* You must commit any additional files (if any) into your repository so we can test your code.
  * Points will be lost if you forget!
* Do not forget, once you have pushed your changes to your repo make sure that you **submit them to Gradescope before the assignment deadline!**

