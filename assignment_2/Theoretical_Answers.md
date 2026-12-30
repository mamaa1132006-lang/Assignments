# Data Structure — Assignment 2: Theoretical Questions

**Question:** What are the differences between Adjacency List and Adjacency Matrix representation of a Graph?

## Short definitions

- **Adjacency Matrix:** a two-dimensional array of size V × V (V = number of vertices). Cell `[i][j]` is 1 (or the edge weight) if there is an edge from vertex *i* to vertex *j*, and 0 otherwise.
- **Adjacency List:** an array of lists with one list per vertex. The list of vertex *i* contains only the vertices that are directly connected to *i* (its neighbours).

## Example

For the undirected graph with edges (A–B), (A–C), (B–C):

Adjacency Matrix:

|   | A | B | C |
| - | - | - | - |
| A | 0 | 1 | 1 |
| B | 1 | 0 | 1 |
| C | 1 | 1 | 0 |

Adjacency List:

```text
A -> B -> C
B -> A -> C
C -> A -> B
```

## Comparison table

| Aspect | Adjacency Matrix | Adjacency List |
| --- | --- | --- |
| Space complexity | O(V²), always, even with few edges | O(V + E), grows only with real edges |
| Check if edge (u, v) exists | O(1), direct cell lookup | O(degree of u), must scan u's list |
| Visit all neighbours of a vertex | O(V), scan the whole row | O(degree of u), only real neighbours |
| Add a vertex | O(V²), the matrix must be rebuilt bigger | O(1), add one empty list |
| Add an edge | O(1) | O(1) |
| Remove an edge | O(1) | O(degree of u), must find it in the list |
| Best for | Dense graphs (many edges) | Sparse graphs (few edges) |
| Implementation | Very simple, just a 2D array | Slightly more code, array of lists |

## Which one should we choose?

- **Adjacency List** is the better default for most real graphs, because real graphs are usually sparse (E is much smaller than V²). It saves memory and makes traversals such as BFS and DFS faster: O(V + E) instead of O(V²).
- **Adjacency Matrix** is better when the graph is dense, when we frequently need to check "is there an edge between u and v?" in O(1), or when the number of vertices is small and simplicity matters more than memory.
