# Space Complexity — Deep Dive

How to **define** and **analyze** space complexity: what we count, auxiliary vs total space, recursion stack, and in-place algorithms. Essential for interviews and for choosing between algorithms when memory is limited.

---

## 1. What Is Space Complexity?

**Space complexity** is how much **extra memory** (beyond the input) an algorithm uses, expressed as a function of input size \( n \) using asymptotic notation (usually Big-O).

- We care about **growth** as \( n \to \infty \), not exact bytes.
- **Input** is usually **not** counted (we're measuring the algorithm's *additional* use of memory).
- **Output** is sometimes excluded when it's the required result (e.g. returned array); clarify in interviews if needed ("excluding the output array").

---

## 2. What We Count

### 2.1 Typically Counted (Auxiliary / Extra Space)

- **Auxiliary arrays** or lists (e.g. merge sort's temporary array).
- **Recursion call stack** (space per frame × maximum depth).
- **Heap allocations** (e.g. new nodes in a tree, temporary objects).
- **Variables** that grow with \( n \) (e.g. a list that stores up to \( n \) elements).

### 2.2 Usually Not Counted (Conventions)

- **Input storage**: The array, list, or graph given as input.
- **Output storage** (when it's the answer): e.g. returned array of size \( n \). Some definitions count it; say "\( O(1) \) extra space excluding output" to be clear.
- **Fixed number of variables** (e.g. a few integers, pointers): \( O(1) \).

**Interview tip**: State your convention: "I'm counting extra/auxiliary space only" or "space is \( O(n) \) including the output array."

---

## 3. Auxiliary Space vs Total Space

- **Auxiliary space**: Extra space used **besides** input (and sometimes output). This is what we usually mean by "space complexity" in interviews.
- **Total space**: Input + output + auxiliary. So total is at least \( \Omega(n) \) if input size is \( n \).

When we say "space complexity \( O(1) \)", we almost always mean **\( O(1) \) auxiliary space** (in-place).

---

## 4. In-Place Algorithms

- **In-place**: The algorithm uses only a **constant** amount of extra memory (\( O(1) \) auxiliary space). Input is typically **modified** to produce the output (e.g. sort the array in place).
- **Not in-place**: Uses extra structures (e.g. temporary array of size \( n \)) → \( O(n) \) or more auxiliary space.

Examples:

- **In-place**: Bubble sort, selection sort, insertion sort, quicksort (excluding recursion stack), in-place heap sort. **Space** \( O(1) \) (or \( O(\log n) \) for quicksort stack if we count it).
- **Not in-place**: Merge sort (needs temporary array) → \( O(n) \) auxiliary.

---

## 5. Recursion and Stack Space

Each recursive call consumes **stack space** for:

- Parameters (e.g. array reference, indices).
- Local variables.
- Return address.

**Space complexity of recursion** = (space per frame) × (maximum depth of the call stack).

### 5.1 Linear Recursion (One Branch)

- Example: factorial, linear search recursively. Depth = \( n \), \( O(1) \) per frame → **\( O(n) \) space**.
- Same as a single loop in terms of *time*, but recursion uses \( O(n) \) stack space; iterative version can be \( O(1) \) space.

### 5.2 Divide-and-Conquer (Two Branches)

- **Depth** is the number of times we divide until base case (e.g. \( \log n \) for "half each time").
- **Space** = \( O(\log n) \) per frame × depth = \( O(\log n) \) if frame is \( O(1) \).
- Example: merge sort recursion: depth \( O(\log n) \), but merge sort also uses \( O(n) \) for the temp array, so **total auxiliary** \( O(n) \). Quicksort: no temp array, but stack depth \( O(\log n) \) average, \( O(n) \) worst → **space** \( O(\log n) \) to \( O(n) \).

### 5.3 Two Branches (No Division of Input Size)

- Example: naive recursive Fibonacci: depth \( n \), but the *tree* of calls has many nodes; the **stack** at any time is only one path, so **max stack depth** \( O(n) \). So recursion **space** is \( O(n) \); **time** is exponential.

---

## 6. Common Space Complexity Classes

| Space | Meaning | Examples |
|-------|--------|----------|
| \( O(1) \) | Constant extra memory | Single loop with a few variables; in-place sort |
| \( O(\log n) \) | Logarithmic extra | Binary search recursion; balanced BST recursion; quicksort stack (average) |
| \( O(n) \) | Linear extra | One extra array of size \( n \); recursion with linear depth; copying list |
| \( O(n^2) \) | Quadratic extra | Matrix of size \( n \times n \); very rare in good algorithms |

---

## 7. Trade-offs: Time vs Space

- **Hash table**: \( O(1) \) average time for lookup, but \( O(n) \) space to store \( n \) elements.
- **Merge sort**: \( O(n \log n) \) time, \( O(n) \) space; **in-place** sorts avoid \( O(n) \) space but may be slower or less stable.
- **Recursion vs iteration**: Recursion can be clearer but uses stack space; iteration often uses \( O(1) \) extra space.

In interviews, after giving time and space, briefly mention trade-offs if relevant ("we're using \( O(n) \) space to get \( O(n) \) time").

---

## 8. Interview Checklist

1. **Define \( n \)** (e.g. length of array, number of nodes).
2. **State convention**: "I'm considering auxiliary/extra space only."
3. **Count**: extra arrays, recursion depth × frame size, any structure that grows with \( n \).
4. **In-place**: if no growing structures and only a constant number of variables (and maybe \( O(\log n) \) stack), say "\( O(1) \) auxiliary" or "\( O(\log n) \) due to recursion stack."
5. **Clarify output**: "Space is \( O(1) \) excluding the output array."

---

## 9. Summary

- **Space complexity** = growth of **extra/auxiliary** memory with \( n \) (input usually not counted).
- **In-place** = \( O(1) \) auxiliary (often with \( O(\log n) \) stack for recursion).
- **Recursion** adds stack space = (space per frame) × (max depth).
- **Auxiliary** vs **total** space: we usually report auxiliary; total = input + output + auxiliary.
- Always state what you're counting (auxiliary only, including output, etc.) when answering in interviews.

---

## For the interview

- Say **"O(1) extra space"** or **"O(1) auxiliary"** for in-place algorithms; mention **"O(log n) stack"** if recursion is used (e.g. Quick Sort).
- If the solution returns a new array, say **"space O(n) for the output"** or **"O(1) extra excluding the result"** so the interviewer knows your convention.
