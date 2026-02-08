# ArrayList

**ArrayList** is a resizable-array implementation of the **List** interface. It provides fast random access by index and is the most commonly used list in Java.

---

## Declaration & Creation

```java
import java.util.ArrayList;
import java.util.List;

List<String> list = new ArrayList<>();        // Preferred: program to interface
ArrayList<Integer> nums = new ArrayList<>();  // Concrete type when needed
ArrayList<String> withCapacity = new ArrayList<>(100);  // Initial capacity
```

---

## Reference Image: ArrayList (from the Internet)

*Internal structure and resizing — see diagram on: [GeeksforGeeks – Internal Working of ArrayList](https://www.geeksforgeeks.org/internal-working-of-arraylist-in-java/) | [Oracle ArrayList API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayList.html)*

---

## Internal Structure

- Backed by a **dynamic array** (`Object[]`).
- When the array is full, a new larger array is created and elements are copied (typically 1.5x or 2x growth).
- **Random access**: O(1) for `get(i)` and `set(i, e)`.

---

## Time Complexity (Average)

| Operation | Complexity |
|-----------|------------|
| `get(index)` | O(1) |
| `set(index, e)` | O(1) |
| `add(e)` at end | O(1) amortized |
| `add(index, e)` | O(n) |
| `remove(index)` | O(n) |
| `remove(Object)` | O(n) |
| `indexOf(Object)` | O(n) |

---

## Common Operations

```java
ArrayList<String> arr = new ArrayList<>();
arr.add("A");
arr.add("B");
arr.add("C");
arr.add(1, "X");        // [A, X, B, C]
String s = arr.get(2);  // "B"
arr.set(0, "Z");        // [Z, X, B, C]
arr.remove(1);          // [Z, B, C]
int size = arr.size();
boolean empty = arr.isEmpty();
arr.clear();
```

---

## Initial Capacity

- Default initial capacity is **10**.
- If you know the approximate size, use `new ArrayList<>(initialCapacity)` to reduce reallocations.

```java
ArrayList<Integer> list = new ArrayList<>(1000);
```

---

## Null & Duplicates

- **Null** elements are allowed.
- **Duplicates** are allowed.

---

## When to Use

- Need ordered elements with index-based access.
- More reads/updates by index than insertions/deletions in the middle.
- Default choice for a general-purpose list.

For frequent insert/remove at **head or tail**, consider **LinkedList** or **ArrayDeque**. See **[03_LinkedList.md](03_LinkedList.md)**.

---

## Example 1: Dynamic Growth and Random Access

**Explanation**: ArrayList is backed by an array. When we add elements and exceed capacity, the array grows (typically 1.5×). get(i) and set(i, e) are O(1) because they are direct array access.

### Full Code

```java
import java.util.ArrayList;

public class ArrayListGrowthDemo {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        System.out.println("Initial size: " + list.size());

        for (int i = 1; i <= 5; i++) {
            list.add(i * 10);
            System.out.println("After add(" + (i * 10) + "): " + list + ", size=" + list.size());
        }

        System.out.println("\nRandom access: list.get(2) = " + list.get(2));
        list.set(2, 999);
        System.out.println("After set(2, 999): " + list);

        list.add(2, 55);  // insert 55 at index 2
        System.out.println("After add(2, 55): " + list);
    }
}
```

### Output

```
Initial size: 0
After add(10): [10], size=1
After add(20): [10, 20], size=2
After add(30): [10, 20, 30], size=3
After add(40): [10, 20, 30, 40], size=4
After add(50): [10, 20, 30, 40, 50], size=5

Random access: list.get(2) = 30
After set(2, 999): [10, 20, 999, 40, 50]
After add(2, 55): [10, 20, 55, 999, 40, 50]
```

### Dry Run

| Step | Operation | list (logical) | get(2) | Note |
|------|-----------|----------------|--------|------|
| 1–5 | add(10), add(20), ... | [10, 20, 30, 40, 50] | — | Capacity may grow when full |
| 6 | get(2) | — | 30 | O(1) array access |
| 7 | set(2, 999) | [10, 20, 999, 40, 50] | — | O(1) |
| 8 | add(2, 55) | [10, 20, 55, 999, 40, 50] | — | Shift 999, 40, 50 right → O(n) |

### Diagram: ArrayList Internal (Conceptual)

```
Backing array (after add(2, 55)):
Index:  0    1    2    3    4    5
Value: [10] [20] [55] [999] [40] [50]
       ^---------------------------^
       size = 6, capacity ≥ 6
get(2) → direct access arr[2] → 55  (O(1))
add(2, 55) → shift indices 2..size-1 right, then arr[2]=55  (O(n))
```

### Complexity Summary

| Operation | Complexity | Explanation |
|-----------|------------|-------------|
| get(i) | O(1) | Array index |
| set(i, e) | O(1) | Array write |
| add(e) at end | O(1) amortized | Append; occasional resize O(n) |
| add(i, e) | O(n) | Shift n−i elements |
| remove(i) | O(n) | Shift n−i−1 elements |

---

## Example 2: Removing by Value vs by Index, and Initial Capacity

**Explanation**: remove(Object) removes the first occurrence (linear scan). remove(int) removes by index. Using initial capacity avoids early resizes when size is known.

### Full Code

```java
import java.util.ArrayList;
import java.util.List;

public class ArrayListRemoveDemo {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Apple");
        list.add("Cherry");
        System.out.println("Initial: " + list);

        boolean removed1 = list.remove("Apple");  // removes first "Apple"
        System.out.println("After remove(\"Apple\"): " + list + ", returned " + removed1);

        String removed2 = list.remove(1);  // remove index 1
        System.out.println("After remove(1): " + list + ", removed element: " + removed2);

        // Example with initial capacity (avoids resizing for 1000 elements)
        ArrayList<Integer> big = new ArrayList<>(1000);
        for (int i = 0; i < 5; i++) big.add(i);
        System.out.println("\nArrayList with capacity 1000, size: " + big.size());
    }
}
```

### Output

```
Initial: [Apple, Banana, Apple, Cherry]
After remove("Apple"): [Banana, Apple, Cherry], returned true
After remove(1): [Banana, Cherry], removed element: Apple

ArrayList with capacity 1000, size: 5
```

### Dry Run (remove operations)

| Step | Operation | list | Return value |
|------|-----------|------|--------------|
| 1 | Initial | [Apple, Banana, Apple, Cherry] | — |
| 2 | remove("Apple") | [Banana, Apple, Cherry] | true (first match at index 0) |
| 3 | remove(1) | [Banana, Cherry] | "Apple" (element at index 1) |

### Complexity

| Operation | Complexity | Reason |
|-----------|------------|--------|
| remove("Apple") | O(n) | Scan to find first "Apple", then shift rest left |
| remove(1) | O(n) | Shift elements from index 2 to end left by one |

---

For frequent insert/remove at **head or tail**, consider **LinkedList** or **ArrayDeque**. See **[03_LinkedList.md](03_LinkedList.md)**.
