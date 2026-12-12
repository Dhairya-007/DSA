# DSA

My Java practice code for data structures and algorithms, grouped by topic. Every file except `BitUtils.java` (a helper library) has a `main` method, so you can run it on its own.

| Topic | File | What's in it |
| --- | --- | --- |
| Bit manipulation | [`BitUtils.java`](BIT%20Manipulation/BitUtils.java) | Set, clear and toggle bits, power-of-two check, counting set bits, XOR tricks (single number I/II/III), power set |
| | [`practise.java`](BIT%20Manipulation/practise.java) | Binary ↔ decimal conversion |
| Hashing | [`BasicHashing.java`](Hashing/BasicHashing.java) | Array and `HashMap` frequency counting, highest and lowest frequency |
| Linked lists | [`LinkedListStruct.java`](LinkedList/LinkedListStruct.java) | Singly linked list: build, search, length, insert and delete at head, tail, index or before a value |
| | [`DoubleLinkedList.java`](LinkedList/DoubleLinkedList.java) | The same operations on a doubly linked list |
| | [`GenericLinkedList.java`](LinkedList/GenericLinkedList.java) | A generic linked list |
| Maths | [`BasicMaths.java`](Maths/BasicMaths.java) | Digits, reverse, GCD, palindrome and Armstrong numbers, divisors, primes, fast power, Sieve of Eratosthenes |
| Patterns | [`PatternPractice.java`](Patterns/PatternPractice.java), [`MediumPatten.java`](Patterns/MediumPatten.java) | Star and number patterns |
| Recursion | [`BasicRecursion.java`](Recursion/BasicRecursion.java) | Fibonacci, sums, factorials, reversing an array, palindrome checks |
| Sorting | [`AllSorting.java`](Sorting/AllSorting.java) | Selection, bubble, insertion (iterative and recursive), merge sort, quick sort |

## Run a file

From the repo root. Most folders are Java packages, so run the class by its package name:

```bash
javac -d out Sorting/AllSorting.java
java -cp out Sorting.AllSorting
```

The `BIT Manipulation` files have no package (the folder name has a space), so run them by class name:

```bash
javac -d out "BIT Manipulation"/*.java
java -cp out practise
```
