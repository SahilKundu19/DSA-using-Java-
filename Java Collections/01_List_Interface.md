# List Interface

The **List** interface extends **Collection** and represents an **ordered sequence** of elements. Duplicates are allowed; elements are accessed by index.

---

## Reference Image: List (from the Internet)

*List in the Collection hierarchy — see: 
![Oracle List API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/List.html) 
| 
![Wikimedia – Java Collection hierarchy](https://commons.wikimedia.org/wiki/File:Java.util.Collection_hierarchy.svg)*

---

## Package & Declaration

```java
import java.util.List;

List<E> list;  // E = element type
```

---

## Key Characteristics

| Property | Description |
|----------|-------------|
| **Order** | Insertion order is maintained |
| **Duplicates** | Allowed |
| **Index** | Zero-based; random access by position |
| **Null** | Allowed (implementation-dependent) |

---

## Common Methods

| Method | Description |
|--------|-------------|
| `add(E e)` | Append element at end |
| `add(int index, E e)` | Insert at index |
| `get(int index)` | Return element at index |
| `set(int index, E e)` | Replace element at index |
| `remove(int index)` | Remove and return element at index |
| `remove(Object o)` | Remove first occurrence of object |
| `indexOf(Object o)` | Index of first occurrence, or -1 |
| `lastIndexOf(Object o)` | Index of last occurrence, or -1 |
| `subList(int from, int to)` | View of portion [from, to) |
| `listIterator()` | ListIterator for bidirectional traversal |
| `size()`, `isEmpty()`, `clear()` | From Collection |

---

## Implementations

| Class | When to Use |
|-------|-------------|
| **ArrayList** | Default choice; fast random access, dynamic array |
| **LinkedList** | Frequent insert/remove at head/tail; doubly linked list |
| **Vector** | Legacy; thread-safe, generally prefer ArrayList + sync if needed |
| **Stack** | LIFO; prefer ArrayDeque for new code |

---

---

## Example 1: Basic List Operations (Insertion Order & Index Access)

**Explanation**: List maintains insertion order and allows duplicates. We add names, access by index, insert at a specific position, and use indexOf/lastIndexOf.

### Full Code

```java
import java.util.ArrayList;
import java.util.List;

public class ListBasicDemo {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Alice");
        names.add("Bob");
        names.add("Alice");
        System.out.println("After add: " + names);

        System.out.println("Element at index 1: " + names.get(1));

        names.add(1, "Charlie");  // insert at index 1
        System.out.println("After add(1, Charlie): " + names);

        int firstAlice = names.indexOf("Alice");
        int lastAlice = names.lastIndexOf("Alice");
        System.out.println("First index of Alice: " + firstAlice);
        System.out.println("Last index of Alice: " + lastAlice);

        names.set(0, "Alicia");
        System.out.println("After set(0, Alicia): " + names);

        String removed = names.remove(2);
        System.out.println("Removed at index 2: " + removed);
        System.out.println("Final list: " + names);
    }
}
```

### Output

```
After add: [Alice, Bob, Alice]
Element at index 1: Bob
After add(1, Charlie): [Alice, Charlie, Bob, Alice]
First index of Alice: 0
Last index of Alice: 3
After set(0, Alicia): [Alicia, Charlie, Bob, Alice]
Removed at index 2: Bob
Final list: [Alicia, Charlie, Alice]
```

### Dry Run

| Step | Operation | names list | Notes |
|------|-----------|------------|--------|
| 1 | `add("Alice")` | [Alice] | Append at end |
| 2 | `add("Bob")` | [Alice, Bob] | Append |
| 3 | `add("Alice")` | [Alice, Bob, Alice] | Duplicate allowed |
| 4 | `get(1)` | — | Returns "Bob" |
| 5 | `add(1, "Charlie")` | [Alice, Charlie, Bob, Alice] | Elements at index ≥1 shift right |
| 6 | `indexOf("Alice")` | — | Returns 0 (first occurrence) |
| 7 | `lastIndexOf("Alice")` | — | Returns 3 (last occurrence) |
| 8 | `set(0, "Alicia")` | [Alicia, Charlie, Bob, Alice] | Replace at index 0 |
| 9 | `remove(2)` | [Alicia, Charlie, Alice] | Remove "Bob"; elements after shift left |

### Complexity

| Operation | Complexity | Reason |
|-----------|------------|--------|
| add(e) | O(1) amortized | Append at end |
| add(index, e) | O(n) | Shift elements from index to end |
| get(index) | O(1) | Direct array access |
| set(index, e) | O(1) | Direct array write |
| indexOf(o) | O(n) | Linear scan |
| lastIndexOf(o) | O(n) | Linear scan from end |
| remove(index) | O(n) | Shift elements after index |

---

## Example 2: subList View and ListIterator

**Explanation**: subList returns a *view* of a portion of the list (backed by the original). Changes to the view reflect in the original. We also iterate using ListIterator (bidirectional).

### Full Code

```java
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class ListSubListDemo {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        for (int i = 1; i <= 6; i++) numbers.add(i * 10);  // [10, 20, 30, 40, 50, 60]
        System.out.println("Original: " + numbers);

        List<Integer> sub = numbers.subList(1, 4);  // view of [20, 30, 40]
        System.out.println("subList(1,4): " + sub);

        sub.set(0, 99);  // modify view → affects original
        System.out.println("After sub.set(0,99): " + numbers);

        System.out.println("\nIterating with ListIterator (forward then backward):");
        ListIterator<Integer> it = numbers.listIterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();
        while (it.hasPrevious()) {
            System.out.print(it.previous() + " ");
        }
    }
}
```

### Output

```
Original: [10, 20, 30, 40, 50, 60]
subList(1,4): [20, 30, 40]
After sub.set(0,99): [10, 99, 30, 40, 50, 60]

Iterating with ListIterator (forward then backward):
10 99 30 40 50 60
60 50 40 30 99 10
```

### Dry Run (subList)

| Step | Operation | numbers | sub (view of [1,4)) |
|------|-----------|---------|----------------------|
| 1 | Initial | [10, 20, 30, 40, 50, 60] | — |
| 2 | subList(1,4) | — | [20, 30, 40] |
| 3 | sub.set(0, 99) | [10, **99**, 30, 40, 50, 60] | [99, 30, 40] |

subList is a *view*: sub.get(0) is numbers.get(1). So sub.set(0, 99) sets numbers[1] = 99.

### Diagram: subList as View

```
numbers:  [10] [20] [30] [40] [50] [60]
 index:    0    1    2    3    4    5
                  ^---------^
                  subList(1, 4) → view of indices 1, 2, 3
                  sub.set(0, 99) → numbers[1] = 99
```

### Complexity

| Operation | Complexity |
|-----------|------------|
| subList(from, to) | O(1) — creates view, no copy |
| sub.set(i, e) | O(1) — updates backing list |
| ListIterator next/previous | O(1) per step |

---

See **[02_ArrayList.md](02_ArrayList.md)** and **[03_LinkedList.md](03_LinkedList.md)** for implementation details.
