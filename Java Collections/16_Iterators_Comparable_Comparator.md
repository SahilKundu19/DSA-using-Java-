# Iterators, Comparable, and Comparator

Notes on **iterating** over collections and on **ordering** (natural and custom) for sorted collections and sorting.

---

## Reference Image (from the Internet)

*Iterator/ListIterator and sorting — see: [Oracle Iterator API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Iterator.html) | [Oracle Comparator API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Comparator.html)*

---

## Iterator

**Iterator** allows traversing a collection one element at a time and optionally removing the current element.

### Declaration

```java
import java.util.Iterator;

Iterator<E> it = collection.iterator();
```

### Methods

| Method | Description |
|--------|-------------|
| `hasNext()` | true if more elements |
| `next()` | Next element; throws NoSuchElementException if none |
| `remove()` | Removes last element returned by next(); optional operation |
| `forEachRemaining(Consumer)` | Performs action on remaining elements |

### Example

```java
List<String> list = Arrays.asList("A", "B", "C");
Iterator<String> it = list.iterator();
while (it.hasNext()) {
    String s = it.next();
    System.out.println(s);
}
```

### Enhanced for-loop

The **for-each** loop uses an iterator internally:

```java
for (String s : list) {
    System.out.println(s);
}
```

### ListIterator (List only)

**ListIterator** extends **Iterator** and supports **bidirectional** traversal and **index-based** operations:

```java
ListIterator<String> lit = list.listIterator();
lit.hasNext();
lit.next();
lit.hasPrevious();
lit.previous();
lit.nextIndex();
lit.previousIndex();
lit.set(e);   // replace last returned
lit.add(e);   // insert before next
```

---

## Comparable

**Comparable** defines **natural ordering** for a class. Used by **TreeSet**, **TreeMap**, **Collections.sort(list)**, **Arrays.sort(array)** when no Comparator is given.

### Declaration

```java
public class Person implements Comparable<Person> {
    private String name;
    private int age;

    @Override
    public int compareTo(Person other) {
        return this.age - other.age;  // ascending by age
        // or: return Integer.compare(this.age, other.age);
    }
}
```

### Contract

- `a.compareTo(b) < 0` → a before b  
- `a.compareTo(b) == 0` → a equals b (for ordering)  
- `a.compareTo(b) > 0` → a after b  

Must be **consistent with equals**: if `a.equals(b)` then `a.compareTo(b) == 0`. Prefer `Integer.compare`, `Double.compare`, `String.compareTo` to avoid overflow/edge cases.

---

## Comparator

**Comparator** defines **custom ordering** without modifying the class. Pass it to **TreeSet**, **TreeMap**, **Collections.sort(list, comparator)**, **Arrays.sort(array, comparator)**.

### Declaration

```java
import java.util.Comparator;

Comparator<Person> byAge = Comparator.comparingInt(Person::getAge);
Comparator<Person> byName = Comparator.comparing(Person::getName);
Comparator<Person> byAgeDesc = Comparator.comparingInt(Person::getAge).reversed();
Comparator<Person> byAgeThenName = Comparator
    .comparingInt(Person::getAge)
    .thenComparing(Person::getName);
```

### Lambda / Anonymous

```java
Comparator<Person> byAge = (a, b) -> Integer.compare(a.getAge(), b.getAge());
Comparator<String> byLength = (a, b) -> Integer.compare(a.length(), b.length());
```

### Common Factory Methods

| Method | Description |
|--------|-------------|
| `Comparator.comparing(Function)` | Compare by key (Comparable) |
| `Comparator.comparingInt(ToIntFunction)` | Compare by int key |
| `Comparator.comparingDouble(ToDoubleFunction)` | Compare by double key |
| `.reversed()` | Reverse order |
| `.thenComparing(Comparator)` | Secondary sort |
| `Comparator.naturalOrder()` | Natural order |
| `Comparator.reverseOrder()` | Reverse natural order |
| `Comparator.nullsFirst(Comparator)` | Nulls before non-nulls |
| `Comparator.nullsLast(Comparator)` | Nulls after non-nulls |

---

## Diagram: Iterator vs ListIterator

```
Iterator (forward only):
  list: [A][B][C]
  it.next() → A, then B, then C

ListIterator (bidirectional):
  list: [A][B][C]
  next() → A; next() → B; previous() → A; next() → B; next() → C
  set(e) replaces last returned; add(e) inserts before next
```

---

## Example 1: Iterator remove() and ListIterator set()/add()

**Explanation**: Iterator.remove() removes the last element returned by next(). ListIterator adds set(e) (replace last returned) and add(e) (insert before next). Must call next() or previous() before remove/set.

### Full Code

```java
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class IteratorDemo {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        list.add("D");

        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String s = it.next();
            if (s.equals("B")) it.remove();
        }
        System.out.println("After Iterator remove B: " + list);

        ListIterator<String> lit = list.listIterator();
        lit.next();
        lit.set("X");
        lit.next();
        lit.add("Y");
        System.out.println("After ListIterator set(0,X) and add(2,Y): " + list);
    }
}
```

### Output

```
After Iterator remove B: [A, C, D]
After ListIterator set(0,X) and add(2,Y): [X, C, Y, D]
```

### Dry Run (Iterator)

| Step | it.next() | Condition | Action | list |
|------|------------|-----------|--------|------|
| 1 | "A" | A != "B" | — | [A, B, C, D] |
| 2 | "B" | B == "B" | remove() | [A, C, D] |
| 3 | "C" | — | — | [A, C, D] |
| 4 | "D" | — | — | [A, C, D] |

### Dry Run (ListIterator)

| Step | Operation | list |
|------|-----------|------|
| 1 | lit.next() → "A" | [A, C, D] |
| 2 | lit.set("X") | [X, C, D] |
| 3 | lit.next() → "C" | [X, C, D] |
| 4 | lit.add("Y") | [X, C, Y, D] |

### Complexity

| Operation | Complexity |
|-----------|------------|
| next(), previous(), remove(), set(), add() | O(1) for ArrayList (amortized for add) |

---

## Example 2: Comparable vs Comparator — Sorting by Age and by Name

**Explanation**: Person implements Comparable<Person> (natural order by age). We also use Comparator.comparing(Person::getName) for name order and chained Comparator (age then name). Collections.sort(list) uses natural order; Collections.sort(list, comp) uses Comparator.

### Full Code

```java
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Person implements Comparable<Person> {
    String name;
    int age;
    Person(String name, int age) { this.name = name; this.age = age; }
    @Override
    public int compareTo(Person other) {
        return Integer.compare(this.age, other.age);
    }
    @Override
    public String toString() { return name + "(" + age + ")"; }
}

public class ComparableComparatorDemo {
    public static void main(String[] args) {
        List<Person> list = new ArrayList<>();
        list.add(new Person("Charlie", 30));
        list.add(new Person("Alice", 25));
        list.add(new Person("Bob", 25));

        Collections.sort(list);
        System.out.println("Sort by age (Comparable): " + list);

        list.sort(Comparator.comparing(p -> p.name));
        System.out.println("Sort by name (Comparator): " + list);

        list.sort(Comparator.comparingInt((Person p) -> p.age).thenComparing(p -> p.name));
        System.out.println("Sort by age then name: " + list);
    }
}
```

### Output

```
Sort by age (Comparable): [Alice(25), Bob(25), Charlie(30)]
Sort by name (Comparator): [Alice(25), Bob(25), Charlie(30)]
Sort by age then name: [Alice(25), Bob(25), Charlie(30)]
```

### Dry Run (Sort by age — Comparable)

| Before sort | After sort (by age) |
|-------------|---------------------|
| [Charlie(30), Alice(25), Bob(25)] | [Alice(25), Bob(25), Charlie(30)] |

compareTo(Alice, Bob) = 0; compareTo(Alice, Charlie) < 0; so Alice, Bob, Charlie.

### Dry Run (Sort by age then name)

| Before | After (age, then name) |
|--------|-------------------------|
| [Charlie(30), Alice(25), Bob(25)] | [Alice(25), Bob(25), Charlie(30)] (age 25: Alice < Bob; then 30) |

### Complexity

| Operation | Complexity |
|-----------|------------|
| Collections.sort(list) | O(n log n) |
| list.sort(Comparator) | O(n log n) |

---

## Summary

- **Iterator**: traverse and optionally remove; use **ListIterator** for lists (bidirectional).
- **Comparable**: natural order for a class; implement **compareTo**.
- **Comparator**: external/custom order; use **Comparator.comparing** and chaining, or lambdas.

See **[17_Collections_Utility_Class.md](17_Collections_Utility_Class.md)** for **Collections.sort** and other utilities.

---

## Diagram: Iterator vs ListIterator

```
Iterator (forward only):
  list: [A, B, C]
  it.next() → A, it.next() → B, it.next() → C

ListIterator (bidirectional):
  list: [A, B, C]
  lit.next() → A; lit.next() → B; lit.previous() → A; lit.nextIndex() → 1
  lit.set("X") → replaces last returned (A) with "X"
```

---

## Example 1: Iterator with remove() and ListIterator Bidirectional

**Explanation**: Iterator allows safe removal during iteration via remove() (removes last element returned by next()). ListIterator adds previous(), set(e), add(e), nextIndex(), previousIndex(). Removing via iterator avoids ConcurrentModificationException.

### Full Code

```java
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class IteratorDemo {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        list.add("D");

        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String s = it.next();
            if (s.equals("B")) it.remove();
        }
        System.out.println("After removing B via iterator: " + list);

        ListIterator<String> lit = list.listIterator();
        while (lit.hasNext()) lit.next();
        System.out.print("Backward: ");
        while (lit.hasPrevious()) {
            System.out.print(lit.previous() + " ");
        }
    }
}
```

### Output

```
After removing B via iterator: [A, C, D]
Backward: D C A
```

### Dry Run (Iterator remove)

| Step | it.next() | Condition | it.remove() | list |
|------|------------|------------|-------------|------|
| 1 | "A" | A != "B" | — | [A, B, C, D] |
| 2 | "B" | B == "B" | remove B | [A, C, D] |
| 3 | "C" | C != "B" | — | [A, C, D] |
| 4 | "D" | D != "B" | — | [A, C, D] |

### Dry Run (ListIterator backward)

| Step | lit | previous() return |
|------|-----|-------------------|
| 1 | at end (after D) | — |
| 2 | previous() | "D" |
| 3 | previous() | "C" |
| 4 | previous() | "A" |

### Complexity

| Operation | Complexity |
|-----------|------------|
| next(), previous() | O(1) |
| remove() | O(1) for ArrayList (shift), O(1) for LinkedList |
| Full iteration | O(n) |

---

## Example 2: Comparable vs Comparator — Sorting by Natural and Custom Order

**Explanation**: Comparable defines natural order (e.g. Person by age); Collections.sort(list) uses it. Comparator defines external order (e.g. by name, or reverse age); Collections.sort(list, comparator) or list.sort(comparator) uses it. Chaining: thenComparing for secondary sort.

### Full Code

```java
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Person {
    String name;
    int age;
    Person(String name, int age) { this.name = name; this.age = age; }
    @Override
    public String toString() { return name + "(" + age + ")"; }
}

public class ComparableComparatorDemo {
    public static void main(String[] args) {
        List<Person> people = new ArrayList<>();
        people.add(new Person("Charlie", 30));
        people.add(new Person("Alice", 25));
        people.add(new Person("Bob", 25));

        Collections.sort(people, Comparator.comparingInt(p -> p.age).thenComparing(p -> p.name));
        System.out.println("By age, then name: " + people);

        people.sort(Comparator.comparing(p -> p.name));
        System.out.println("By name: " + people);

        people.sort(Comparator.comparingInt((Person p) -> p.age).reversed());
        System.out.println("By age descending: " + people);
    }
}
```

### Output

```
By age, then name: [Alice(25), Bob(25), Charlie(30)]
By name: [Alice(25), Bob(25), Charlie(30)]
By age descending: [Charlie(30), Alice(25), Bob(25)]
```

### Dry Run (By age, then name)

| Initial | After sort(by age then name) |
|---------|------------------------------|
| [Charlie(30), Alice(25), Bob(25)] | [Alice(25), Bob(25), Charlie(30)] |

Compare: Alice(25) vs Bob(25) → same age, then compare name "Alice" < "Bob". Charlie(30) > 25 so last.

### Complexity

| Operation | Complexity |
|-----------|------------|
| Collections.sort(list) | O(n log n) |
| list.sort(comparator) | O(n log n) |

---

See **[17_Collections_Utility_Class.md](17_Collections_Utility_Class.md)** for **Collections.sort** and other utilities.
