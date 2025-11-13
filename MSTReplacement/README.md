This program demonstrates how to:
1. Build a Minimum Spanning Tree (MST) from a given graph.
2. Display the MST edges.
3. Remove one edge from the MST.
4. Show the resulting connected components.
5. Find and add a replacement edge so the graph remains a valid MST.



## ▶️ How to Run


1. Compile the program

javac src/*.java

2. Run the program

java -cp src Main

Example Output

Initial MST edges:
1 - 2 (1)
2 - 3 (2)
3 - 4 (3)

Removed edge: 2 - 3 (2)
Components: [[1, 2], [3, 4]]
Replacement edge found: 4 - 1 (4)

New MST:
1 - 2 (1)
3 - 4 (3)
4 - 1 (4)

Description

The program uses Kruskal's algorithm to build the MST.
When one edge is removed, the tree splits into two components.
Then it searches for the minimum weight edge that reconnects the two components while keeping the total weight minimal.