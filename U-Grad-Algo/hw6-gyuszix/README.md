[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/p_Ab-0To)
# Lab05

This is the starting readme for this assignment.  Please edit the following information by removing the "*edit me*" and replace it with appropriate information your assignment. If it is asking you a question, please provide a response.

- Name: Gyula Planky
- Github Account name: gyuszix
- How many hours did it take you to complete this assignment? 3 hours
- Did you collaborate with any other students/TAs/Professors? If so, tell us who and in what capacity.
  - myself
- Did you use any external resources? (Cite them below)
  - chat gpt for understanding hashing better and having random variables
  - wiki the prof put in 

## Logistics

For this assignment (and every assignment/lab), you must login into the servers through `your_khoury_name@login.khoury.northeastern.edu` to complete and test your work. 

### Important notes

* The code you submit to this lab will be the code that we use for your code walk. 
* Your code **should compile and run** on the Khoury machines during code walks. Make sure you test your programs on these machines, as this is where we evaluate your assignments.
* Do not forget, once you have pushed your changes to your repo make sure that you **submit them to Gradescope before the assignment deadline!** 
* We will pull your lab code at the late submission deadline to use in the code walk.
 
## Discussion questions

1. How good is the provided stringHash function -- are we really getting constant time operations with our hashmap? What is the big O of the insert and remove operations with this hash function for our stock market use case? 
It't not very good since it only considers the length of the key when hashing, witch will lead to poor distribution, worse performance in worst case. We are not getting O(1) since there are so many collisions we have to traverse the linked lists all the time. That is also true for insert and remove.



2. Describe the findings from your research about simple hashmap hash functions, which new hash function you decided to use or create, and why you think it is a good choice for our use case. Make sure you talk about the big O in the worst case for your hash function, and that you describe how the hash function works in C. Be sure to describe all the syntax features that are being used in your hash function. You need to know how this code works!

I decided to use polynomial rolling hashing function since it's better for variety, distribution and collisions. It runs on O(1) on average. worst case is still O(n) but that happens much more rarerly. I also chose 53 as the prime. Syntax features are inside the code.



3. In addition, describe why you think the unit test that you've written shows a good worst case for your hash function. 

Unit tests should be descriptive enough what i am testing, but I am testing insertion, lookup, remove, multiple inserts, large data sets, collision handling, linked lists.




4. Discuss what "open addressing" is in regards to hash maps and hash tables.

Open addressing is a another (better in my opinion) way to store elements in a hashmap. Everything will be stored in the same array, collisions will be solved with different strategies like quadratic, linear probing or double hashing. Basically find another address until you find one that is free. Distribution matters. 