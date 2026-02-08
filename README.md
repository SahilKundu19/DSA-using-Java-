# Data Structures & Algorithms (DSA)

A structured repository of **high-level knowledge**, theory, and implementations for **Data Structures and Algorithms** in **Java**. This project serves as a reference for core DSA concepts, the **Java Collections Framework**, and **sorting algorithms**—from basic comparison sorts to divide-and-conquer methods.

**Interview-focused**: Each topic includes **time/space complexity**, **when to use** trade-offs, and **quick revision points** so you can explain algorithms and choose the right data structures confidently in technical interviews.

**This repository is actively maintained and will expand on a daily or weekly basis** with new topics, algorithms, data structures, and problem-solving content. New material will be added regularly to cover more of the DSA landscape.

---

## Table of Contents

- [Overview](#overview)
- [Repository Structure](#repository-structure)
- [Repository Growth & Roadmap](#repository-growth--roadmap)
- [Time and Space Complexity](#time-and-space-complexity)
- [Java Collections Framework](#java-collections-framework)
- [Sorting Algorithms](#sorting-algorithms)
- [High-Level Concepts](#high-level-concepts)
- [How to Use This Repository](#how-to-use-this-repository)
- [Prerequisites](#prerequisites)

---

## Overview

This repository organizes DSA content into two main areas:

| Area | Description |
|------|-------------|
| **Time and Space Complexity** | Asymptotic notation (Big-O, Θ, Ω), time/space analysis, common complexity classes, recurrences, Master Theorem, and interview cheatsheet. |
| **Java Collections** | Interfaces, implementations, and usage of the Java Collections Framework (List, Set, Queue, Map, and utilities). |
| **Sorting Algorithms** | Comparison-based sorting: basic (Bubble, Selection, Insertion) and advanced (Merge Sort, Quick Sort), including recursive variants. |

Each topic typically includes:

- **Intuition** and core ideas  
- **Problem statements** and step-by-step algorithms  
- **Pseudocode** and **Java implementations**  
- **Time and space complexity** analysis  
- **When to use** and trade-offs  

---

## Repository Structure

```
DSA/
├── README.md                    # This file
├── Time and Space Complexity/   # Complexity analysis (notes & interview prep)
│   ├── 00_Complexity_Analysis_Overview.md
│   ├── 01_Asymptotic_Notation_Big_O_Theta_Omega.md
│   ├── 02_Time_Complexity_Deep_Dive.md
│   ├── 03_Space_Complexity_Deep_Dive.md
│   ├── 04_Common_Complexity_Classes_With_Examples.md
│   ├── 05_Recurrence_Relations_And_Master_Theorem.md
│   ├── 06_Data_Structures_Operations_Complexity.md
│   └── 07_Interview_Cheatsheet_And_FAQ.md
├── Java Collections/            # Java Collections Framework
│   ├── 00_Java_Collections_Overview.md
│   ├── 01_List_Interface.md
│   ├── 02_ArrayList.md
│   ├── 03_LinkedList.md
│   ├── 04_Vector_Stack.md
│   ├── 05_Set_Interface.md
│   ├── 06_HashSet.md
│   ├── 07_LinkedHashSet.md
│   ├── 08_TreeSet.md
│   ├── 09_Queue_Interface.md
│   ├── 10_PriorityQueue.md
│   ├── 11_ArrayDeque.md
│   ├── 12_Map_Interface.md
│   ├── 13_HashMap.md
│   ├── 14_LinkedHashMap.md
│   ├── 15_TreeMap.md
│   ├── 16_Iterators_Comparable_Comparator.md
│   └── 17_Collections_Utility_Class.md
└── Sorting Algorithms/
    ├── Sorting-I/               # Basic comparison sorts
    │   ├── Bubble_Sort.java & .md
    │   ├── Selection_Sort.java & .md
    │   └── Insertion_Sort.java & .md
    └── Sorting-II/              # Divide-and-conquer & recursive sorts
        ├── Merge_Sort.java & .md
        ├── Quick_Sort.java & .md
        ├── Recursive_Bubble_Sort.java & .md
        └── Recursive_Insertion_Sort.java & .md
```

---

## Repository Growth & Roadmap

This repository is **continuously growing**. Content is added **on a daily or weekly basis** so that it stays up to date and covers more of Data Structures and Algorithms over time.

### What “expanding” means here

- **New topics**: Additional algorithms (e.g. Heap Sort, Counting Sort, Radix Sort), data structures (Arrays, Strings, Stacks, Queues, Linked Lists, Trees, Graphs, Heaps, Tries, Hash Tables), and problem-solving patterns (Two Pointers, Sliding Window, Binary Search, Greedy, Dynamic Programming, Backtracking).
- **New sections**: New top-level folders (e.g. **Searching**, **Recursion**, **Arrays & Strings**, **Trees**, **Graphs**, **Dynamic Programming**, **Greedy**, **Bit Manipulation**) as topics are added.
- **Deeper coverage**: More examples, variations, edge cases, and interview-style problems within existing topics.
- **Same format**: New material will follow the same style—theory in **`.md`** files (intuition, algorithm, complexity) and runnable **`.java`** code where applicable.

### Update cadence

- **Daily or weekly**: Aim is to add at least one meaningful topic, algorithm, or set of notes per week; smaller updates (fixes, extra examples) may happen daily.
- **README updates**: This README and the [Repository Structure](#repository-structure) section will be updated whenever new major sections or topics are added, so the repo stays easy to navigate.

If you use this repo for learning or reference, consider checking back regularly or watching the repository for new content.

---

## Time and Space Complexity

The **Time and Space Complexity** folder contains detailed notes on asymptotic analysis for **notes**, **future reference**, and **interview preparation**.

### What’s Covered

- **Asymptotic notation**: Big-O, Big-Theta (Θ), Big-Omega (Ω), with formal definitions and rules.
- **Time complexity**: Best / average / worst case, counting operations, loops and recursion.
- **Space complexity**: Auxiliary space, recursion stack, in-place algorithms.
- **Common complexity classes**: O(1), O(log n), O(n), O(n log n), O(n²), O(2^n), O(n!) with **code examples**.
- **Recurrence relations** and the **Master Theorem** for divide-and-conquer (merge sort, binary search).
- **Data structures**: Complexity of operations on arrays, lists, hash tables, trees, heaps, graphs.
- **Interview cheatsheet** and **FAQ**: One-page reference and frequently asked questions with answers.

### Document Index (Time and Space Complexity)

| # | Topic |
|---|--------|
| 0 | [Complexity Analysis Overview](Time%20and%20Space%20Complexity/00_Complexity_Analysis_Overview.md) |
| 1 | Asymptotic Notation (Big-O, Theta, Omega) |
| 2 | Time Complexity Deep Dive |
| 3 | Space Complexity Deep Dive |
| 4 | Common Complexity Classes With Examples |
| 5 | Recurrence Relations and Master Theorem |
| 6 | Data Structures Operations Complexity |
| 7 | Interview Cheatsheet and FAQ |

### Quick Reference (Complexity)

- **Order of growth**: O(1) < O(log n) < O(n) < O(n log n) < O(n²) < O(2^n) < O(n!).
- **Merge sort**: O(n log n) time, O(n) space. **Quick sort**: O(n²) worst, O(n log n) average; O(log n)–O(n) stack.
- **HashMap**: O(1) average get/put; **TreeMap**: O(log n) get/put. **ArrayList** index access O(1); **LinkedList** index access O(n).

---

## Java Collections Framework

The **Java Collections Framework (JCF)** is a unified architecture in `java.util` for representing and manipulating collections of objects. It provides:

- **Interfaces**: Contracts for list, set, queue, deque, and map.
- **Implementations**: Concrete classes such as `ArrayList`, `HashSet`, `HashMap`, `PriorityQueue`, `ArrayDeque`, etc.
- **Algorithms**: Sorting, searching, shuffling via the `Collections` utility class.

### Hierarchy at a Glance

```
Iterable
  └── Collection
        ├── List     → ArrayList, LinkedList, Vector, Stack
        ├── Set      → HashSet, LinkedHashSet, TreeSet
        └── Queue    → LinkedList, PriorityQueue, ArrayDeque
              └── Deque → ArrayDeque, LinkedList

Map (separate from Collection)
  ├── HashMap, LinkedHashMap
  ├── TreeMap
  └── Hashtable (legacy)
```

### Quick Reference: Which Collection to Use?

| Need | Use |
|------|-----|
| Ordered, index-based access | **ArrayList** |
| Frequent insert/remove at head or tail | **LinkedList** or **ArrayDeque** |
| No duplicates, unordered | **HashSet** |
| No duplicates, insertion order | **LinkedHashSet** |
| No duplicates, sorted | **TreeSet** |
| FIFO / LIFO queue | **ArrayDeque** or **LinkedList** |
| Priority-based processing | **PriorityQueue** |
| Key–value pairs, fast lookup | **HashMap** |
| Key–value, insertion order | **LinkedHashMap** |
| Key–value, sorted by keys | **TreeMap** |

### Document Index (Java Collections)

| # | Topic |
|---|--------|
| 0 | [Java Collections Overview](Java%20Collections/00_Java_Collections_Overview.md) |
| 1–4 | List interface, ArrayList, LinkedList, Vector & Stack |
| 5–8 | Set interface, HashSet, LinkedHashSet, TreeSet |
| 9–11 | Queue & Deque, PriorityQueue, ArrayDeque |
| 12–15 | Map interface, HashMap, LinkedHashMap, TreeMap |
| 16–17 | Iterators, Comparable, Comparator; Collections utility class |

### Key Concepts (Collections)

- **Generics**: Use parameterized types, e.g. `List<String>`, `Map<Integer, String>`.
- **No primitives in generics**: Use wrapper types (`Integer`, `Long`, etc.) or consider specialized libraries for performance.
- **Thread safety**: Most implementations are **not** thread-safe; use `Collections.synchronized*()` or `java.util.concurrent.*` for concurrent access.
- **Nulls**: HashSet/HashMap allow one `null`; TreeSet/TreeMap do **not** allow `null` (ordering).

---

## Sorting Algorithms

Sorting is covered in two tiers: **Sorting-I** (basic comparison sorts) and **Sorting-II** (divide-and-conquer and recursive variants).

### Sorting-I: Basic Comparison Sorts

| Algorithm | Idea | Best | Avg | Worst | Space | Stable |
|-----------|------|------|-----|-------|-------|--------|
| **Bubble Sort** | Compare adjacent pairs; larger elements "bubble" to the end. | O(n) | O(n²) | O(n²) | O(1) | Yes |
| **Selection Sort** | Repeatedly select the minimum from the unsorted part and put it at the front. | O(n²) | O(n²) | O(n²) | O(1) | No |
| **Insertion Sort** | Build sorted region by inserting each element into its correct position. | O(n) | O(n²) | O(n²) | O(1) | Yes |

- **Stable**: Equal elements keep their relative order.
- **In-place**: O(1) extra space (excluding recursion stack where applicable).

### Sorting-II: Divide-and-Conquer & Recursive Sorts

| Algorithm | Idea | Best | Avg | Worst | Space | Stable |
|-----------|------|------|-----|-------|-------|--------|
| **Merge Sort** | Divide into halves, sort each, then merge two sorted halves. | O(n log n) | O(n log n) | O(n log n) | O(n) | Yes |
| **Quick Sort** | Pick a pivot, partition (smaller left, larger right), recurse on both sides. | O(n log n) | O(n log n) | O(n²) | O(log n) | No* |
| **Recursive Bubble Sort** | Bubble one max to the end, then recurse on the rest. | O(n) | O(n²) | O(n²) | O(n) | Yes |
| **Recursive Insertion Sort** | Sort first n−1 elements, then insert the last element. | O(n) | O(n²) | O(n²) | O(n) | Yes |

\* Quick Sort can be made stable with extra space; standard in-place version is not.

### High-Level Takeaways (Sorting)

- **Small or nearly sorted data**: Insertion Sort (or Bubble) can be acceptable; simple and low constant factors.
- **General-purpose, predictable performance**: **Merge Sort** — always O(n log n), stable, but uses O(n) extra space.
- **General-purpose, in-place, cache-friendly**: **Quick Sort** — O(n log n) on average, O(n²) worst case (e.g. bad pivot choice).
- **Recursive versions** of Bubble and Insertion are mainly for learning recursion; iterative versions are usually preferred in practice.

Each algorithm in this repo has a matching **`.md`** (theory, steps, complexity) and **`.java`** (runnable code).

---

## High-Level Concepts

### Time Complexity (Big-O)

- **O(1)** — Constant: same cost regardless of input size (e.g. array index access, HashMap get).
- **O(log n)** — Logarithmic: halving problem size (e.g. binary search, balanced tree operations).
- **O(n)** — Linear: one pass over the data (e.g. single loop, linear search).
- **O(n log n)** — Linearithmic: typical for efficient comparison sorts (Merge Sort, Quick Sort average).
- **O(n²)** — Quadratic: nested loops over the same data (e.g. basic Bubble, Selection, Insertion Sort).
- **O(2^n)** / **O(n!)** — Exponential / factorial: avoid for large inputs.

### Space Complexity

- **In-place**: O(1) extra space (or O(log n) for recursion stack in Quick Sort).
- **Out-of-place**: Extra space proportional to input (e.g. Merge Sort’s O(n) auxiliary array).

### Choosing Data Structures (Summary)

- **Indexed access, ordered**: **List** (e.g. ArrayList).
- **Uniqueness, no order**: **Set** (e.g. HashSet).
- **Uniqueness, sorted**: **TreeSet** (or sorted collections).
- **FIFO/LIFO**: **Queue/Deque** (e.g. ArrayDeque).
- **Priority**: **PriorityQueue** (heap).
- **Key–value lookup**: **Map** (e.g. HashMap for speed, TreeMap for order).

---

## How to Use This Repository

1. **Interview prep**: Use the **"Interview quick facts"** and **"Common interview questions"** sections at the end of each `.md` for last-minute revision and to practice explaining concepts aloud.
2. **Study theory**: Open the relevant **`.md`** file (e.g. `Java Collections/00_Java_Collections_Overview.md` or `Sorting Algorithms/Sorting-I/Bubble_Sort.md`) for intuition, algorithm steps, and complexity.
3. **Run code**: Each sorting algorithm has a **`.java`** file. Compile and run from the algorithm’s directory, e.g.:
   ```bash
   cd "Sorting Algorithms/Sorting-I"
   javac Bubble_Sort.java
   java Bubble_Sort
   ```
   Or from the repo root (adjust path to the class):
   ```bash
   javac "Sorting Algorithms/Sorting-I/Bubble_Sort.java"
   java -cp "Sorting Algorithms/Sorting-I" Bubble_Sort
   ```
4. **Navigate**: Use this README and the **Table of Contents** to jump to Java Collections or Sorting, then use each section’s document index or file list to find the exact topic.

---

## Prerequisites

- **Java**: JDK 8 or later (for running `.java` files and using modern collections API).
- **Familiarity**: Basic Java syntax, arrays, loops, and methods. Understanding of recursion helps for Sorting-II and recursive sort variants.

---

*This repository is intended for learning and reference. Use it to build a strong foundation in data structures, collections, and sorting. Because the repo expands on a daily or weekly basis with more topics, you can expect new algorithms, data structures, and problem-solving content to be added over time—so check back often for updates.*
