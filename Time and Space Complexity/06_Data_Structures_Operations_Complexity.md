# Complexity of Common Data Structures and Operations

A **reference table** and short notes on **time** and **space** complexity of operations on arrays, lists, stacks, queues, hash tables, trees, and heaps. Use for interview prep and when choosing the right data structure.

---

## 1. Arrays (Static / Dynamic)

Assume **dynamic array** (e.g. ArrayList) when “resize” is possible; **static array** when size is fixed.

| Operation | Time | Space | Notes |
|-----------|------|--------|--------|
| Access by index `arr[i]` | \( O(1) \) | \( O(1) \) | Direct index |
| Search (unsorted) | \( O(n) \) | \( O(1) \) | Linear scan |
| Search (sorted) | \( O(\log n) \) | \( O(1) \) | Binary search |
| Insert at end (dynamic) | \( O(1) \) amortized | \( O(1) \) | Amortized: resize sometimes \( O(n) \) |
| Insert at index \( i \) | \( O(n) \) | \( O(1) \) | Shift elements |
| Delete at index \( i \) | \( O(n) \) | \( O(1) \) | Shift elements |
| Copy array | \( O(n) \) | \( O(n) \) | New array of size \( n \) |

---

## 2. Linked List (Singly / Doubly)

Assume we have a **reference to the node** when insertion/deletion is “at position”; otherwise we may need \( O(n) \) to find the node.

| Operation | Time | Space | Notes |
|-----------|------|--------|--------|
| Access by index | \( O(n) \) | \( O(1) \) | Traverse from head |
| Search | \( O(n) \) | \( O(1) \) | Linear scan |
| Insert at head | \( O(1) \) | \( O(1) \) | With head ref |
| Insert at tail | \( O(1) \) | \( O(1) \) | With tail ref (doubly) |
| Insert at node (given ref) | \( O(1) \) | \( O(1) \) | After/before given node |
| Delete at head | \( O(1) \) | \( O(1) \) | With head ref |
| Delete at node (given ref) | \( O(1) \) | \( O(1) \) | With prev ref (doubly) or copy-next trick (singly) |
| Delete by value | \( O(n) \) | \( O(1) \) | Search then delete |

---

## 3. Stack (Array or Linked List)

| Operation | Time | Space | Notes |
|-----------|------|--------|--------|
| Push | \( O(1) \) amortized (array) / \( O(1) \) (list) | \( O(1) \) | |
| Pop | \( O(1) \) | \( O(1) \) | |
| Peek / Top | \( O(1) \) | \( O(1) \) | |
| Search | \( O(n) \) | \( O(1) \) | Not a primary operation |

---

## 4. Queue (Array-based or Linked List)

| Operation | Time | Space | Notes |
|-----------|------|--------|--------|
| Enqueue | \( O(1) \) amortized (array) / \( O(1) \) (list) | \( O(1) \) | |
| Dequeue | \( O(1) \) | \( O(1) \) | |
| Front / Peek | \( O(1) \) | \( O(1) \) | |
| Search | \( O(n) \) | \( O(1) \) | Not a primary operation |

---

## 5. Hash Table (HashMap / HashSet)

Assume **average case**: good hash function, reasonable load factor. **Worst case** (many collisions) can degrade to \( O(n) \) per operation.

| Operation | Time (average) | Time (worst) | Space | Notes |
|-----------|----------------|--------------|--------|--------|
| Insert / Put | \( O(1) \) | \( O(n) \) | \( O(1) \) per key | Amortized \( O(1) \) |
| Get / Lookup | \( O(1) \) | \( O(n) \) | \( O(1) \) | |
| Delete / Remove | \( O(1) \) | \( O(n) \) | \( O(1) \) | |
| Contains key | \( O(1) \) | \( O(n) \) | \( O(1) \) | |
| Iteration (all keys) | \( O(n + \text{buckets}) \) | — | \( O(1) \) extra | \( n \) = number of entries |

---

## 6. Balanced BST (e.g. Red-Black Tree, AVL — TreeSet / TreeMap)

\( n \) = number of nodes.

| Operation | Time | Space | Notes |
|-----------|------|--------|--------|
| Search | \( O(\log n) \) | \( O(\log n) \) recursion / \( O(1) \) iterative | |
| Insert | \( O(\log n) \) | \( O(\log n) \) recursion / \( O(1) \) iterative | |
| Delete | \( O(\log n) \) | \( O(\log n) \) recursion / \( O(1) \) iterative | |
| Min / Max | \( O(\log n) \) | \( O(1) \) | With pointer to leftmost/rightmost: \( O(1) \) |
| In-order traversal (all) | \( O(n) \) | \( O(\log n) \) stack (iterative with stack) | Visit each node once |

---

## 7. Heap (Min-Heap / Max-Heap — PriorityQueue)

\( n \) = number of elements.

| Operation | Time | Space | Notes |
|-----------|------|--------|--------|
| Insert / Add | \( O(\log n) \) | \( O(1) \) | Bubble up |
| Extract min/max | \( O(\log n) \) | \( O(1) \) | Bubble down |
| Peek (min/max) | \( O(1) \) | \( O(1) \) | Root |
| Build heap from \( n \) elements | \( O(n) \) | \( O(1) \) | Bottom-up heapify |
| Heap sort | \( O(n \log n) \) | \( O(1) \) | \( n \) extract-min + build heap \( O(n) \) |

---

## 8. Graph Representations

- **\( V \)** = number of vertices, **\( E \)** = number of edges.

### 8.1 Adjacency List

| Operation | Time | Space | Notes |
|-----------|------|--------|--------|
| Add vertex | \( O(1) \) | \( O(1) \) | |
| Add edge | \( O(1) \) | \( O(1) \) | Append to list |
| Check edge (u, v) | \( O(\deg(u)) \) | \( O(1) \) | Scan u’s list |
| DFS / BFS (full graph) | \( O(V + E) \) | \( O(V) \) | Visit each vertex and edge once |
| Storage | — | \( O(V + E) \) | |

### 8.2 Adjacency Matrix

| Operation | Time | Space | Notes |
|-----------|------|--------|--------|
| Add vertex | \( O(V^2) \) | \( O(V^2) \) | New matrix |
| Add edge | \( O(1) \) | \( O(1) \) | Set cell |
| Check edge (u, v) | \( O(1) \) | \( O(1) \) | Direct lookup |
| DFS / BFS (full graph) | \( O(V^2) \) | \( O(V^2) \) | Matrix size |
| Storage | — | \( O(V^2) \) | |

---

## 9. Java Collections Quick Reference

| Collection | get / contains | add / insert | remove | Notes |
|------------|----------------|--------------|--------|--------|
| **ArrayList** | \( O(1) \) index | \( O(1) \) amortized end, \( O(n) \) at index | \( O(n) \) | Dynamic array |
| **LinkedList** | \( O(n) \) index | \( O(1) \) at ends (with ref) | \( O(1) \) at node (with ref) | Doubly linked |
| **HashSet** | \( O(1) \) avg | \( O(1) \) avg | \( O(1) \) avg | Hash table |
| **TreeSet** | \( O(\log n) \) | \( O(\log n) \) | \( O(\log n) \) | Balanced BST |
| **HashMap** | \( O(1) \) avg | \( O(1) \) avg | \( O(1) \) avg | Hash table |
| **TreeMap** | \( O(\log n) \) | \( O(\log n) \) | \( O(\log n) \) | Balanced BST |
| **PriorityQueue** | \( O(1) \) peek | \( O(\log n) \) add | \( O(\log n) \) poll | Heap |

---

## 10. When to Use Which (Interview Tips)

- **Need index access / random access** → **Array / ArrayList** (\( O(1) \) access).
- **Need fast lookup by key** → **HashMap** (\( O(1) \) average); **TreeMap** if order or range queries matter (\( O(\log n) \)).
- **Need fast membership (set)** → **HashSet** (\( O(1) \) average); **TreeSet** if sorted order needed (\( O(\log n) \)).
- **Need min/max or priority** → **Heap / PriorityQueue** (\( O(\log n) \) insert/extract, \( O(1) \) peek).
- **Frequent insert/delete at ends** → **LinkedList** or **ArrayDeque** (\( O(1) \) at ends).
- **Graph: sparse** → **Adjacency list** (\( O(V+E) \) space and traversal). **Dense** or need \( O(1) \) edge check → **Adjacency matrix** (\( O(V^2) \) space).

Use this file with [07_Interview_Cheatsheet_And_FAQ.md](07_Interview_Cheatsheet_And_FAQ.md) for quick lookup during prep.
