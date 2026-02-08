# Collections Utility Class

**Collections** is a utility class in `java.util` that provides **static methods** for operating on or returning collections: sorting, searching, shuffling, synchronization, immutability, etc.

---

## Reference Image (from the Internet)

*Collections utility — see: [Oracle Collections API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Collections.html) | [Oracle Collections Framework Overview](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/doc-files/coll-overview.html)*

---

## Package & Usage

```java
import java.util.Collections;

// All methods are static
Collections.sort(list);
Collections.reverse(list);
// etc.
```

---

## Sorting

| Method | Description |
|--------|-------------|
| `sort(List<T> list)` | Sorts list in **natural order** (T must implement Comparable) |
| `sort(List<T> list, Comparator<? super T> c)` | Sorts list using **Comparator** |
| `reverse(List<?> list)` | Reverses order **in place** |
| `shuffle(List<?> list)` | Randomly shuffles **in place** |
| `rotate(List<?> list, int distance)` | Rotates list; positive = right, negative = left |
| `swap(List<?> list, int i, int j)` | Swaps elements at i and j |

### Examples

```java
List<String> list = new ArrayList<>(Arrays.asList("Banana", "Apple", "Cherry"));
Collections.sort(list);           // [Apple, Banana, Cherry]
Collections.reverse(list);        // [Cherry, Banana, Apple]
Collections.shuffle(list);        // random order
Collections.rotate(list, 1);      // last element moves to front
```

---

## Searching

| Method | Description |
|--------|-------------|
| `binarySearch(List<? extends Comparable<? super T>> list, T key)` | Binary search; list must be **sorted**; returns index or -(insertion point)-1 |
| `binarySearch(List<? extends T> list, T key, Comparator<? super T> c)` | Binary search with Comparator |
| `frequency(Collection<?> c, Object o)` | Number of times o appears |
| `indexOfSubList(List<?> source, List<?> target)` | First index of target in source, or -1 |
| `lastIndexOfSubList(List<?> source, List<?> target)` | Last index of target in source, or -1 |

### Example

```java
List<Integer> list = Arrays.asList(1, 3, 5, 7, 9);
int idx = Collections.binarySearch(list, 5);   // 2
int idx2 = Collections.binarySearch(list, 4); // -3 (insert at 2)
int freq = Collections.frequency(list, 3);     // 1
```

---

## Min / Max

| Method | Description |
|--------|-------------|
| `min(Collection<? extends T> coll)` | Minimum (natural order) |
| `min(Collection<? extends T> coll, Comparator<? super T> comp)` | Minimum (Comparator) |
| `max(Collection<? extends T> coll)` | Maximum (natural order) |
| `max(Collection<? extends T> coll, Comparator<? super T> comp)` | Maximum (Comparator) |

```java
List<Integer> list = Arrays.asList(3, 1, 4, 1, 5);
int min = Collections.min(list);  // 1
int max = Collections.max(list);  // 5
```

---

## Unmodifiable / Immutable Views

| Method | Description |
|--------|-------------|
| `unmodifiableList(List<? extends T> list)` | Read-only view of list |
| `unmodifiableSet(Set<? extends T> s)` | Read-only view of set |
| `unmodifiableMap(Map<? extends K, ? extends V> m)` | Read-only view of map |
| `unmodifiableCollection(Collection<? extends T> c)` | Read-only view of collection |

Changes to the **backing** collection are visible; attempts to **modify** the view throw **UnsupportedOperationException**.

```java
List<String> list = new ArrayList<>(Arrays.asList("A", "B"));
List<String> readOnly = Collections.unmodifiableList(list);
readOnly.add("C");  // UnsupportedOperationException
list.add("C");     // OK; readOnly now shows [A, B, C]
```

---

## Empty Collections

| Method | Description |
|--------|-------------|
| `emptyList()` | Immutable empty list |
| `emptySet()` | Immutable empty set |
| `emptyMap()` | Immutable empty map |

Prefer over `new ArrayList<>()` when you need an immutable empty collection.

---

## Singleton Collections

| Method | Description |
|--------|-------------|
| `singletonList(T o)` | Immutable list of one element |
| `singleton(T o)` | Immutable set of one element |
| `singletonMap(K key, V value)` | Immutable map of one entry |

---

## Synchronized Collections (Thread-Safety)

| Method | Description |
|--------|-------------|
| `synchronizedList(List<T> list)` | Thread-safe list (sync on list) |
| `synchronizedSet(Set<T> s)` | Thread-safe set |
| `synchronizedMap(Map<K,V> m)` | Thread-safe map |

**Iteration** must be synchronized on the returned collection:

```java
List<String> list = Collections.synchronizedList(new ArrayList<>());
synchronized (list) {
    for (String s : list) {
        // ...
    }
}
```

For concurrent access, **java.util.concurrent** (e.g. **ConcurrentHashMap**, **CopyOnWriteArrayList**) is often preferable.

---

## Copy / Fill

| Method | Description |
|--------|-------------|
| `copy(List<? super T> dest, List<? extends T> src)` | Copy src into dest (dest must have size ≥ src) |
| `fill(List<? super T> list, T obj)` | Replace every element with obj |
| `nCopies(int n, T o)` | Immutable list of n copies of o |

```java
List<String> list = new ArrayList<>(Arrays.asList("A", "B", "C"));
Collections.fill(list, "X");  // [X, X, X]
List<String> copies = Collections.nCopies(3, "Hi");  // [Hi, Hi, Hi]
```

---

## Summary

- **Sorting**: `sort`, `reverse`, `shuffle`, `rotate`, `swap`
- **Search**: `binarySearch`, `frequency`, `indexOfSubList`
- **Min/Max**: `min`, `max`
- **Views**: `unmodifiable*`, `empty*`, `singleton*`, `synchronized*`
- **Other**: `copy`, `fill`, `nCopies`

Use **Collections** for one-off operations on lists/sets/maps; for streams and lambdas, see **Stream API** and **List.sort(Comparator)**.

---

## Diagram: sort / reverse / binarySearch

```
List: [30, 10, 20]
       ↓ Collections.sort(list)
List: [10, 20, 30]
       ↓ Collections.reverse(list)
List: [30, 20, 10]

binarySearch([10,20,30], 20) → index 1 (found)
binarySearch([10,20,30], 25) → -3 (insertion point 2: -(2)-1 = -3)
```

---

## Example 1: sort, reverse, binarySearch, frequency, min/max

**Explanation**: Collections.sort(list) sorts in natural order (in place). reverse(list) reverses in place. binarySearch(list, key) requires sorted list; returns index if found, else -(insertion point)-1. frequency(c, o) counts occurrences; min/max use natural order or Comparator.

### Full Code

```java
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Arrays;

public class CollectionsSortSearchDemo {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(30, 10, 20, 40, 20));
        System.out.println("Original: " + list);

        Collections.sort(list);
        System.out.println("After sort: " + list);

        int idx = Collections.binarySearch(list, 20);
        System.out.println("binarySearch(list, 20): " + idx);

        int idx2 = Collections.binarySearch(list, 25);
        System.out.println("binarySearch(list, 25): " + idx2 + " (insert at " + (-idx2 - 1) + ")");

        int freq = Collections.frequency(list, 20);
        System.out.println("frequency(20): " + freq);

        System.out.println("min: " + Collections.min(list) + ", max: " + Collections.max(list));

        Collections.reverse(list);
        System.out.println("After reverse: " + list);
    }
}
```

### Output

```
Original: [30, 10, 20, 40, 20]
After sort: [10, 20, 20, 30, 40]
binarySearch(list, 20): 1
binarySearch(list, 25): -4 (insert at 3)
frequency(20): 2
min: 10, max: 40
After reverse: [40, 30, 20, 20, 10]
```

### Dry Run

| Step | Operation | list |
|------|-----------|------|
| 1 | Original | [30, 10, 20, 40, 20] |
| 2 | sort | [10, 20, 20, 30, 40] |
| 3 | binarySearch(20) | index 1 (first 20) |
| 4 | binarySearch(25) | -4 (insert at index 3) |
| 5 | frequency(20) | 2 |
| 6 | min, max | 10, 40 |
| 7 | reverse | [40, 30, 20, 20, 10] |

### Complexity

| Operation | Complexity |
|-----------|------------|
| sort | O(n log n) |
| reverse | O(n) |
| binarySearch | O(log n) |
| frequency | O(n) |
| min, max | O(n) |

---

## Example 2: shuffle, rotate, swap, fill, unmodifiableList

**Explanation**: shuffle(list) randomizes order in place. rotate(list, distance) shifts: positive = right (last becomes first). swap(list, i, j) exchanges elements. fill(list, obj) replaces all with obj. unmodifiableList(list) returns a read-only view; modifying the view throws UnsupportedOperationException.

### Full Code

```java
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Arrays;

public class CollectionsMiscDemo {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(Arrays.asList("A", "B", "C", "D"));
        System.out.println("Original: " + list);

        Collections.rotate(list, 1);
        System.out.println("After rotate(list, 1): " + list);

        Collections.rotate(list, -1);
        System.out.println("After rotate(list, -1): " + list);

        Collections.swap(list, 0, 2);
        System.out.println("After swap(0, 2): " + list);

        Collections.fill(list, "X");
        System.out.println("After fill(\"X\"): " + list);

        List<String> mutable = new ArrayList<>(Arrays.asList("P", "Q"));
        List<String> readOnly = Collections.unmodifiableList(mutable);
        System.out.println("Read-only view: " + readOnly);
        mutable.add("R");
        System.out.println("After mutable.add(R), readOnly: " + readOnly);
    }
}
```

### Output

```
Original: [A, B, C, D]
After rotate(list, 1): [D, A, B, C]
After rotate(list, -1): [A, B, C, D]
After swap(0, 2): [C, B, A, D]
After fill("X"): [X, X, X, X]
Read-only view: [P, Q]
After mutable.add(R), readOnly: [P, Q, R]
```

### Dry Run (rotate and swap)

| Step | list | Explanation |
|------|------|--------------|
| 1 | [A, B, C, D] | Original |
| 2 | rotate(1) | [D, A, B, C] — last (D) moves to front |
| 3 | rotate(-1) | [A, B, C, D] — first (A) moves to back |
| 4 | swap(0, 2) | [C, B, A, D] — swap A and C |
| 5 | fill("X") | [X, X, X, X] |

### Dry Run (unmodifiableList)

| Step | mutable | readOnly | Note |
|------|---------|----------|------|
| 1 | [P, Q] | [P, Q] | View backed by mutable |
| 2 | mutable.add("R") | [P, Q, R] | Change visible in view |
| 3 | readOnly.add("S") | — | UnsupportedOperationException |

### Complexity

| Operation | Complexity |
|-----------|------------|
| shuffle | O(n) |
| rotate | O(n) |
| swap | O(1) |
| fill | O(n) |
| unmodifiableList | O(1) (view only) |

---

Use **Collections** for one-off operations on lists/sets/maps; for streams and lambdas, see **Stream API** and **List.sort(Comparator)**.
