# HashSet

**HashSet** is a hash-table-based implementation of **Set**. It stores unique elements with **no guaranteed order**. Add, remove, and contains are O(1) on average.

---

## Declaration & Creation

```java
import java.util.HashSet;
import java.util.Set;

Set<String> set = new HashSet<>();
HashSet<Integer> nums = new HashSet<>();
HashSet<String> withCapacity = new HashSet<>(100);
HashSet<String> fromCollection = new HashSet<>(someList);
```

---

## Reference Image: HashSet (from the Internet)

*Hash table structure (HashSet is backed by HashMap) — see diagram on: [Oracle HashSet API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/HashSet.html) | [GeeksforGeeks – HashSet in Java](https://www.geeksforgeeks.org/hashset-in-java/)*

---

## Internal Structure

- Backed by a **HashMap** (elements are keys; a dummy value is used).
- Elements must have correct **hashCode()** and **equals()** for correct behavior.
- **Order**: not guaranteed; may change when the table is resized.

---

## Time Complexity (Average)

| Operation | Complexity |
|-----------|------------|
| `add(e)` | O(1) |
| `remove(o)` | O(1) |
| `contains(o)` | O(1) |
| `size()`, `isEmpty()` | O(1) |
| Iteration | O(capacity + size) |

---

## Common Operations

```java
HashSet<String> set = new HashSet<>();
set.add("A");
set.add("B");
set.add("A");           // no effect
System.out.println(set); // [A, B] or [B, A]
set.remove("A");
boolean has = set.contains("B");
int n = set.size();
set.clear();
```

---

## Null Element

- **One null** element is allowed.

---

## hashCode and equals

For custom objects, override **hashCode()** and **equals()** consistently:

- If `a.equals(b)` then `a.hashCode() == b.hashCode()`.
- Objects that are equal must have the same hash code.

---

## When to Use

- Need a **set of unique elements** with fast add/remove/contains.
- Order does not matter.
- Default choice for a general-purpose set.

For **insertion order**, use **LinkedHashSet**. For **sorted** elements, use **TreeSet**. See **[07_LinkedHashSet.md](07_LinkedHashSet.md)** and **[08_TreeSet.md](08_TreeSet.md)**.

---

## Diagram: HashSet Internal (Conceptual)

```
Hash table (buckets):
  bucket 0: null
  bucket 1: [key="Banana"] → null
  bucket 2: [key="Apple"] → null
  ...
  bucket n: [key="Cherry"] → null

hashCode("Apple") % capacity → bucket index
equals() used to resolve collisions / find exact match
```

---

## Example 1: HashSet — Uniqueness and O(1) contains

**Explanation**: HashSet stores unique elements; add/remove/contains are O(1) on average. Order is not guaranteed. We add duplicates (ignored), then check contains and remove.

### Full Code

```java
import java.util.HashSet;
import java.util.Set;

public class HashSetDemo {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>();
        set.add("Apple");
        set.add("Banana");
        set.add("Cherry");
        set.add("Apple");
        set.add("Banana");
        System.out.println("After adds (duplicates ignored): " + set);
        System.out.println("size(): " + set.size());

        System.out.println("contains(\"Cherry\"): " + set.contains("Cherry"));
        set.remove("Banana");
        System.out.println("After remove(\"Banana\"): " + set);
        System.out.println("contains(\"Banana\"): " + set.contains("Banana"));
    }
}
```

### Output

```
After adds (duplicates ignored): [Apple, Cherry, Banana]
size(): 3
contains("Cherry"): true
After remove("Banana"): [Apple, Cherry]
contains("Banana"): false
```

### Dry Run

| Step | Operation | set | size |
|------|-----------|-----|------|
| 1 | add("Apple") | {Apple} | 1 |
| 2 | add("Banana") | {Apple, Banana} | 2 |
| 3 | add("Cherry") | {Apple, Banana, Cherry} | 3 |
| 4 | add("Apple") | {Apple, Banana, Cherry} | 3 (no change) |
| 5 | add("Banana") | {Apple, Banana, Cherry} | 3 (no change) |
| 6 | remove("Banana") | {Apple, Cherry} | 2 |

### Complexity

| Operation | Complexity | Reason |
|-----------|------------|--------|
| add(e) | O(1) average | Hash to bucket, add if not present |
| contains(o) | O(1) average | Hash to bucket, equals in bucket |
| remove(o) | O(1) average | Hash to bucket, unlink node |

---

## Example 2: Custom Object in HashSet — hashCode and equals

**Explanation**: For custom objects, HashSet uses hashCode() to choose bucket and equals() to detect duplicates. If we don't override them, two distinct instances with same fields are treated as different. Overriding both gives correct uniqueness by "value".

### Full Code

```java
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

class Student {
    int id;
    String name;
    Student(int id, String name) { this.id = id; this.name = name; }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student s = (Student) o;
        return id == s.id && Objects.equals(name, s.name);
    }
    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }
    @Override
    public String toString() { return "Student(" + id + "," + name + ")"; }
}

public class HashSetCustomObjectDemo {
    public static void main(String[] args) {
        Set<Student> set = new HashSet<>();
        set.add(new Student(1, "Alice"));
        set.add(new Student(2, "Bob"));
        set.add(new Student(1, "Alice"));  // same "value", different instance
        System.out.println("With hashCode/equals: " + set + ", size=" + set.size());

        set.remove(new Student(2, "Bob"));
        System.out.println("After remove(new Student(2,\"Bob\")): " + set);
    }
}
```

### Output

```
With hashCode/equals: [Student(1,Alice), Student(2,Bob)], size=2
After remove(new Student(2,"Bob")): [Student(1,Alice)]
```

### Dry Run

| Step | Operation | set | Notes |
|------|-----------|-----|--------|
| 1 | add(Student(1,"Alice")) | {S1} | hashCode/equals used |
| 2 | add(Student(2,"Bob")) | {S1, S2} | |
| 3 | add(Student(1,"Alice")) | {S1, S2} | equals(S1, new) → true, not added |
| 4 | remove(Student(2,"Bob")) | {S1} | equals(S2, new) → true, removed |

### Complexity

| Operation | Complexity |
|-----------|------------|
| add/remove/contains | O(1) average (with good hashCode spread) |

---

For **insertion order**, use **LinkedHashSet**. For **sorted** elements, use **TreeSet**. See **[07_LinkedHashSet.md](07_LinkedHashSet.md)** and **[08_TreeSet.md](08_TreeSet.md)**.
