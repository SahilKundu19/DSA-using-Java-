# TreeSet

**TreeSet** is a **red-black tree** implementation of **Set**. Elements are stored in **sorted order** (natural ordering or a custom **Comparator**). No null elements are allowed.

---

## Declaration & Creation

```java
import java.util.TreeSet;
import java.util.Set;
import java.util.Comparator;

Set<String> set = new TreeSet<>();                    // natural order
TreeSet<Integer> nums = new TreeSet<>();
TreeSet<Person> byAge = new TreeSet<>(Comparator.comparingInt(Person::getAge));
TreeSet<String> reverse = new TreeSet<>(Comparator.reverseOrder());
```

---

## Reference Image: TreeSet (from the Internet)

*Red-black tree structure — see diagram on: [Oracle TreeSet API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/TreeSet.html) | [Red-Black Tree (Wikimedia)](https://commons.wikimedia.org/wiki/Category:Red-black_trees) | [TreeMap/TreeSet internally (Stack Overflow)](https://stackoverflow.com/questions/21329662/explanation-of-red-black-tree-based-implementation-of-treemap-in-java)*

![Red-black tree (conceptual)](https://upload.wikimedia.org/wikipedia/commons/thumb/6/66/Red-black_tree_example.svg/500px-Red-black_tree_example.svg.png)

*Above: Red-black tree example (source: [Wikimedia Commons](https://commons.wikimedia.org/wiki/File:Red-black_tree_example.svg), CC BY-SA 3.0). TreeSet uses a similar structure.*

---

## Internal Structure

- **Red-black tree**: self-balancing BST.
- In-order traversal gives sorted order.
- All operations that depend on order (e.g. first, last, subSet) are O(log n).

---

## Time Complexity

| Operation | Complexity |
|-----------|------------|
| `add(e)` | O(log n) |
| `remove(o)` | O(log n) |
| `contains(o)` | O(log n) |
| `first()`, `last()` | O(log n) |
| `ceiling(e)`, `floor(e)`, etc. | O(log n) |
| Iteration (in order) | O(n) |

---

## Ordering

- **Natural order**: elements must implement **Comparable**.
- **Custom order**: pass a **Comparator** to the constructor.

```java
TreeSet<String> natural = new TreeSet<>();
natural.add("Banana");
natural.add("Apple");
System.out.println(natural);  // [Apple, Banana]

TreeSet<Integer> descending = new TreeSet<>(Comparator.reverseOrder());
descending.add(3);
descending.add(1);
descending.add(2);
System.out.println(descending);  // [3, 2, 1]
```

---

## NavigableSet Methods

TreeSet implements **NavigableSet**; useful methods:

| Method | Description |
|--------|-------------|
| `first()` | Smallest element |
| `last()` | Largest element |
| `ceiling(e)` | Smallest element ≥ e |
| `floor(e)` | Largest element ≤ e |
| `higher(e)` | Smallest element > e |
| `lower(e)` | Largest element < e |
| `headSet(to)` | View of elements < to |
| `tailSet(from)` | View of elements ≥ from |
| `subSet(from, to)` | View [from, to) |

---

## Null

- **Null** is **not** allowed (ordering cannot be defined).

---

## When to Use

- Need a **sorted set** or **range queries** (e.g. "all elements between 10 and 20").
- Willing to pay O(log n) for add/remove/contains in exchange for ordering.

For unordered uniqueness, use **HashSet** or **LinkedHashSet**. See **[06_HashSet.md](06_HashSet.md)** and **[07_LinkedHashSet.md](07_LinkedHashSet.md)**.

---

## Diagram: TreeSet (Red-Black Tree — Conceptual)

```
         [20]
        /    \
     [10]    [30]
     /  \    /  \
   [5] [15] [25] [35]

In-order: 5, 10, 15, 20, 25, 30, 35 (sorted)
first() → 5, last() → 35
ceiling(22) → 25, floor(22) → 20
```

---

## Example 1: Sorted Set and NavigableSet Methods

**Explanation**: TreeSet keeps elements sorted (natural order by default). first()/last() give min/max; ceiling(e)/floor(e) give smallest ≥ e / largest ≤ e. All these are O(log n).

### Full Code

```java
import java.util.TreeSet;
import java.util.Set;

public class TreeSetDemo {
    public static void main(String[] args) {
        Set<Integer> set = new TreeSet<>();
        set.add(30);
        set.add(10);
        set.add(20);
        set.add(25);
        set.add(5);
        System.out.println("TreeSet (sorted): " + set);

        TreeSet<Integer> tree = (TreeSet<Integer>) set;
        System.out.println("first(): " + tree.first());
        System.out.println("last(): " + tree.last());
        System.out.println("ceiling(22): " + tree.ceiling(22));
        System.out.println("floor(22): " + tree.floor(22));
        System.out.println("higher(20): " + tree.higher(20));
        System.out.println("lower(20): " + tree.lower(20));
    }
}
```

### Output

```
TreeSet (sorted): [5, 10, 20, 25, 30]
first(): 5
last(): 30
ceiling(22): 25
floor(22): 20
higher(20): 25
lower(20): 10
```

### Dry Run

| Step | Operation | set (sorted) |
|------|-----------|--------------|
| 1–5 | add(30), add(10), ... | [5, 10, 20, 25, 30] |
| 6 | first() | 5 (smallest) |
| 7 | last() | 30 (largest) |
| 8 | ceiling(22) | 25 (smallest ≥ 22) |
| 9 | floor(22) | 20 (largest ≤ 22) |
| 10 | higher(20) | 25 (smallest > 20) |
| 11 | lower(20) | 10 (largest < 20) |

### Complexity

| Operation | Complexity |
|-----------|------------|
| add(e) | O(log n) |
| first(), last(), ceiling(), floor() | O(log n) |
| Iteration (in order) | O(n) |

---

## Example 2: Custom Comparator (Descending and by Field)

**Explanation**: We can pass a Comparator to TreeSet for custom order: e.g. reverse natural order, or sort by a field (e.g. age). No null keys allowed.

### Full Code

```java
import java.util.Comparator;
import java.util.TreeSet;
import java.util.Set;

public class TreeSetComparatorDemo {
    public static void main(String[] args) {
        Set<String> reverse = new TreeSet<>(Comparator.reverseOrder());
        reverse.add("Banana");
        reverse.add("Apple");
        reverse.add("Cherry");
        System.out.println("Reverse order: " + reverse);

        Set<Integer> descending = new TreeSet<>(Comparator.reverseOrder());
        descending.add(3);
        descending.add(1);
        descending.add(2);
        System.out.println("Descending integers: " + descending);
    }
}
```

### Output

```
Reverse order: [Cherry, Banana, Apple]
Descending integers: [3, 2, 1]
```

### Dry Run

| Step | reverse (TreeSet, reverseOrder()) | descending |
|------|-----------------------------------|------------|
| 1 | add("Banana") → [Banana] | — |
| 2 | add("Apple") → [Banana, Apple] (reverse: Apple before Banana?) | No: reverse string order: [Banana, Apple] then [Cherry, Banana, Apple] |
| 3 | add("Cherry") → [Cherry, Banana, Apple] | — |
| 4 | — | add 3,1,2 → [3, 2, 1] |

### Complexity

| Operation | Complexity |
|-----------|------------|
| add(e) with Comparator | O(log n) |
| first() / last() | O(log n) |

---

For unordered uniqueness, use **HashSet** or **LinkedHashSet**. See **[06_HashSet.md](06_HashSet.md)** and **[07_LinkedHashSet.md](07_LinkedHashSet.md)**.
