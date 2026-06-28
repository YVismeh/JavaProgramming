// ======================================================
// File: 03_Collections_Generics.java
// Topics: Collections Framework, List, Set, Map, Queue,
//         Generics, Comparable, Comparator, Iterator,
//         Sorting, Searching, Utility Methods
// ======================================================

import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;

public class Collections_Generics {
    
    public static void main(String[] args) {
        
        System.out.println("========== Part 1: Collection Interface Hierarchy ==========\n");
        
        // Collection interface hierarchy:
        // Iterable (interface)
        //   └── Collection (interface)
        //         ├── List (interface) - ArrayList, LinkedList, Vector, Stack
        //         ├── Set (interface) - HashSet, LinkedHashSet, TreeSet
        //         └── Queue (interface) - PriorityQueue, LinkedList, ArrayDeque
        // Map (interface) - HashMap, LinkedHashMap, TreeMap, Hashtable
        
        
        System.out.println("========== Part 2: List Interface ==========\n");
        
        // ----- 2.1 ArrayList (dynamic array, fast random access) -----
        System.out.println("--- ArrayList ---");
        ArrayList<String> arrayList = new ArrayList<>();
        
        // Adding elements
        arrayList.add("Apple");
        arrayList.add("Banana");
        arrayList.add("Cherry");
        arrayList.add(1, "Blueberry");  // Insert at index
        System.out.println("After adds: " + arrayList);
        
        // Accessing elements
        System.out.println("Get index 2: " + arrayList.get(2));
        System.out.println("Size: " + arrayList.size());
        System.out.println("Contains 'Banana'? " + arrayList.contains("Banana"));
        System.out.println("Index of 'Cherry': " + arrayList.indexOf("Cherry"));
        
        // Removing elements
        arrayList.remove("Banana");
        arrayList.remove(1);
        System.out.println("After removes: " + arrayList);
        
        // Updating elements
        arrayList.set(0, "Apricot");
        System.out.println("After set: " + arrayList);
        
        // Bulk operations
        ArrayList<String> moreFruits = new ArrayList<>(Arrays.asList("Mango", "Orange"));
        arrayList.addAll(moreFruits);
        System.out.println("After addAll: " + arrayList);
        
        // ----- 2.2 LinkedList (implements List and Deque) -----
        System.out.println("\n--- LinkedList ---");
        LinkedList<Integer> linkedList = new LinkedList<>();
        
        // List operations
        linkedList.add(10);
        linkedList.add(20);
        linkedList.add(30);
        System.out.println("LinkedList: " + linkedList);
        
        // Deque operations (queue behavior)
        linkedList.addFirst(5);
        linkedList.addLast(35);
        System.out.println("After addFirst/addLast: " + linkedList);
        
        linkedList.removeFirst();
        linkedList.removeLast();
        System.out.println("After removeFirst/removeLast: " + linkedList);
        
        // Stack operations
        linkedList.push(100);  // Add to front
        System.out.println("After push: " + linkedList);
        Integer popped = linkedList.pop();  // Remove from front
        System.out.println("Popped: " + popped + ", List: " + linkedList);
        
        // Queue operations
        linkedList.offer(40);  // Add to end
        System.out.println("After offer: " + linkedList);
        Integer peeked = linkedList.peek();  // View first
        Integer polled = linkedList.poll();  // Remove first
        System.out.println("Peeked: " + peeked + ", Polled: " + polled + ", List: " + linkedList);
        
        // ----- 2.3 Vector (synchronized, legacy) -----
        System.out.println("\n--- Vector (legacy, thread-safe) ---");
        Vector<String> vector = new Vector<>();
        vector.add("A");
        vector.add("B");
        vector.add("C");
        System.out.println("Vector: " + vector);
        System.out.println("First element: " + vector.firstElement());
        System.out.println("Last element: " + vector.lastElement());
        
        // ----- 2.4 Stack (extends Vector, LIFO) -----
        System.out.println("\n--- Stack (LIFO) ---");
        Stack<String> stack = new Stack<>();
        stack.push("First");
        stack.push("Second");
        stack.push("Third");
        System.out.println("Stack: " + stack);
        System.out.println("Top element (peek): " + stack.peek());
        System.out.println("Pop: " + stack.pop());
        System.out.println("After pop: " + stack);
        System.out.println("Search for 'First': " + stack.search("First"));  // 1-based index
        
        // ----- 2.5 ArrayList vs LinkedList performance -----
        System.out.println("\n--- ArrayList vs LinkedList Performance ---");
        int elements = 100000;
        
        // ArrayList add at end
        long start = System.nanoTime();
        ArrayList<Integer> arrList = new ArrayList<>();
        for (int i = 0; i < elements; i++) arrList.add(i);
        long end = System.nanoTime();
        System.out.println("ArrayList add at end: " + (end - start) / 1000000 + " ms");
        
        // LinkedList add at end
        start = System.nanoTime();
        LinkedList<Integer> linkList = new LinkedList<>();
        for (int i = 0; i < elements; i++) linkList.add(i);
        end = System.nanoTime();
        System.out.println("LinkedList add at end: " + (end - start) / 1000000 + " ms");
        
        // ArrayList add at beginning (slow)
        start = System.nanoTime();
        arrList = new ArrayList<>();
        for (int i = 0; i < 10000; i++) arrList.add(0, i);
        end = System.nanoTime();
        System.out.println("ArrayList add at beginning: " + (end - start) / 1000000 + " ms");
        
        // LinkedList add at beginning (fast)
        start = System.nanoTime();
        linkList = new LinkedList<>();
        for (int i = 0; i < 10000; i++) linkList.addFirst(i);
        end = System.nanoTime();
        System.out.println("LinkedList add at beginning: " + (end - start) / 1000000 + " ms");
        
        
        System.out.println("\n========== Part 3: Set Interface ==========\n");
        
        // ----- 3.1 HashSet (no order, no duplicates, O(1)) -----
        System.out.println("--- HashSet ---");
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("Apple");
        hashSet.add("Banana");
        hashSet.add("Cherry");
        hashSet.add("Apple");  // Duplicate - ignored
        hashSet.add("Date");
        System.out.println("HashSet: " + hashSet);
        System.out.println("Size: " + hashSet.size());
        System.out.println("Contains 'Banana'? " + hashSet.contains("Banana"));
        
        hashSet.remove("Date");
        System.out.println("After remove: " + hashSet);
        
        // ----- 3.2 LinkedHashSet (insertion order maintained) -----
        System.out.println("\n--- LinkedHashSet (maintains insertion order) ---");
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("Zebra");
        linkedHashSet.add("Apple");
        linkedHashSet.add("Monkey");
        linkedHashSet.add("Banana");
        System.out.println("LinkedHashSet: " + linkedHashSet);  // Preserves insertion order
        
        // ----- 3.3 TreeSet (sorted order - natural or custom) -----
        System.out.println("\n--- TreeSet (sorted) ---");
        TreeSet<Integer> treeSet = new TreeSet<>();
        treeSet.add(50);
        treeSet.add(10);
        treeSet.add(80);
        treeSet.add(30);
        treeSet.add(60);
        treeSet.add(20);
        System.out.println("TreeSet (sorted): " + treeSet);
        
        // Navigation methods
        System.out.println("First: " + treeSet.first());
        System.out.println("Last: " + treeSet.last());
        System.out.println("Lower than 50: " + treeSet.lower(50));
        System.out.println("Higher than 50: " + treeSet.higher(50));
        System.out.println("Floor of 55: " + treeSet.floor(55));
        System.out.println("Ceiling of 55: " + treeSet.ceiling(55));
        System.out.println("HeadSet (< 50): " + treeSet.headSet(50));
        System.out.println("TailSet (>= 50): " + treeSet.tailSet(50));
        System.out.println("SubSet (20-60): " + treeSet.subSet(20, true, 60, true));
        
        // ----- 3.4 TreeSet with custom comparator -----
        System.out.println("\n--- TreeSet with custom comparator (reverse order) ---");
        TreeSet<String> reverseSet = new TreeSet<>(Comparator.reverseOrder());
        reverseSet.add("Apple");
        reverseSet.add("Banana");
        reverseSet.add("Cherry");
        System.out.println("Reverse order: " + reverseSet);
        
        // ----- 3.5 Set operations (union, intersection, difference) -----
        System.out.println("\n--- Set Operations ---");
        HashSet<Integer> set1 = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));
        HashSet<Integer> set2 = new HashSet<>(Arrays.asList(4, 5, 6, 7, 8));
        
        // Union
        HashSet<Integer> union = new HashSet<>(set1);
        union.addAll(set2);
        System.out.println("Union: " + union);
        
        // Intersection
        HashSet<Integer> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);
        System.out.println("Intersection: " + intersection);
        
        // Difference (set1 - set2)
        HashSet<Integer> difference = new HashSet<>(set1);
        difference.removeAll(set2);
        System.out.println("Difference (set1 - set2): " + difference);
        
        // Symmetric difference
        HashSet<Integer> symDiff = new HashSet<>(set1);
        symDiff.addAll(set2);
        HashSet<Integer> temp = new HashSet<>(set1);
        temp.retainAll(set2);
        symDiff.removeAll(temp);
        System.out.println("Symmetric difference: " + symDiff);
        
        
        System.out.println("\n========== Part 4: Map Interface ==========\n");
        
        // ----- 4.1 HashMap (no order, key-value pairs, O(1)) -----
        System.out.println("--- HashMap ---");
        HashMap<String, Integer> hashMap = new HashMap<>();
        
        // Adding key-value pairs
        hashMap.put("Apple", 95);
        hashMap.put("Banana", 65);
        hashMap.put("Cherry", 85);
        hashMap.put("Apple", 100);  // Overwrites previous value
        System.out.println("HashMap: " + hashMap);
        
        // Accessing values
        System.out.println("Value for 'Apple': " + hashMap.get("Apple"));
        System.out.println("Value for 'Orange' (default): " + hashMap.getOrDefault("Orange", -1));
        System.out.println("Contains key 'Banana'? " + hashMap.containsKey("Banana"));
        System.out.println("Contains value 100? " + hashMap.containsValue(100));
        System.out.println("Size: " + hashMap.size());
        
        // Iterating through HashMap
        System.out.println("\nIterating HashMap:");
        for (Map.Entry<String, Integer> entry : hashMap.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }
        
        // Key set and values
        System.out.println("Keys: " + hashMap.keySet());
        System.out.println("Values: " + hashMap.values());
        
        // Removing
        hashMap.remove("Banana");
        System.out.println("After remove: " + hashMap);
        
        // ----- 4.2 LinkedHashMap (maintains insertion order) -----
        System.out.println("\n--- LinkedHashMap (insertion order) ---");
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("Zebra", 3);
        linkedHashMap.put("Apple", 5);
        linkedHashMap.put("Monkey", 2);
        linkedHashMap.put("Banana", 4);
        System.out.println("LinkedHashMap: " + linkedHashMap);
        
        // Access order LinkedHashMap (LRU cache)
        System.out.println("\n--- LinkedHashMap with access order (LRU) ---");
        LinkedHashMap<String, Integer> lruCache = new LinkedHashMap<>(16, 0.75f, true);
        lruCache.put("A", 1);
        lruCache.put("B", 2);
        lruCache.put("C", 3);
        System.out.println("Initial: " + lruCache);
        
        lruCache.get("A");  // Access A - moves to end
        System.out.println("After accessing 'A': " + lruCache);
        
        lruCache.put("D", 4);
        System.out.println("After adding 'D': " + lruCache);
        
        // ----- 4.3 TreeMap (sorted by keys) -----
        System.out.println("\n--- TreeMap (sorted by keys) ---");
        TreeMap<String, Integer> treeMap = new TreeMap<>();
        treeMap.put("Orange", 70);
        treeMap.put("Apple", 95);
        treeMap.put("Banana", 65);
        treeMap.put("Cherry", 85);
        treeMap.put("Date", 75);
        System.out.println("TreeMap: " + treeMap);
        
        // Navigation methods
        System.out.println("First key: " + treeMap.firstKey());
        System.out.println("Last key: " + treeMap.lastKey());
        System.out.println("Lower key than 'Cherry': " + treeMap.lowerKey("Cherry"));
        System.out.println("Higher key than 'Cherry': " + treeMap.higherKey("Cherry"));
        System.out.println("Floor key for 'C': " + treeMap.floorKey("C"));
        System.out.println("Ceiling key for 'C': " + treeMap.ceilingKey("C"));
        System.out.println("HeadMap ( < 'Cherry' ): " + treeMap.headMap("Cherry"));
        System.out.println("TailMap ( >= 'Cherry' ): " + treeMap.tailMap("Cherry"));
        System.out.println("SubMap: " + treeMap.subMap("Apple", "Date"));
        
        // ----- 4.4 Hashtable (synchronized, no null keys/values, legacy) -----
        System.out.println("\n--- Hashtable (legacy, thread-safe) ---");
        Hashtable<String, Integer> hashtable = new Hashtable<>();
        hashtable.put("One", 1);
        hashtable.put("Two", 2);
        hashtable.put("Three", 3);
        System.out.println("Hashtable: " + hashtable);
        // hashtable.put(null, 4);  // NullPointerException!
        
        // ----- 4.5 ConcurrentHashMap (thread-safe, high concurrency) -----
        System.out.println("\n--- ConcurrentHashMap (thread-safe) ---");
        ConcurrentHashMap<String, Integer> concurrentMap = new ConcurrentHashMap<>();
        concurrentMap.put("A", 1);
        concurrentMap.put("B", 2);
        concurrentMap.put("C", 3);
        System.out.println("ConcurrentHashMap: " + concurrentMap);
        
        // computeIfAbsent
        concurrentMap.computeIfAbsent("D", k -> 4);
        System.out.println("After computeIfAbsent: " + concurrentMap);
        
        // merge
        concurrentMap.merge("A", 10, (oldVal, newVal) -> oldVal + newVal);
        System.out.println("After merge: " + concurrentMap);
        
        
        System.out.println("\n========== Part 5: Queue Interface ==========\n");
        
        // ----- 5.1 PriorityQueue (heap-based, natural order) -----
        System.out.println("--- PriorityQueue (min-heap) ---");
        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        priorityQueue.add(30);
        priorityQueue.add(10);
        priorityQueue.add(50);
        priorityQueue.add(20);
        priorityQueue.add(40);
        System.out.println("PriorityQueue: " + priorityQueue);
        System.out.println("Poll: " + priorityQueue.poll());  // Removes smallest
        System.out.println("After poll: " + priorityQueue);
        System.out.println("Peek: " + priorityQueue.peek());
        
        // Max-heap with custom comparator
        System.out.println("\n--- PriorityQueue (max-heap) ---");
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        maxHeap.addAll(Arrays.asList(30, 10, 50, 20, 40));
        System.out.println("Max-heap: " + maxHeap);
        System.out.println("Poll: " + maxHeap.poll());  // Removes largest
        
        // ----- 5.2 ArrayDeque (double-ended queue) -----
        System.out.println("\n--- ArrayDeque (faster than Stack & LinkedList for queue ops) ---");
        ArrayDeque<String> deque = new ArrayDeque<>();
        
        // As queue (FIFO)
        deque.offer("First");
        deque.offer("Second");
        deque.offer("Third");
        System.out.println("As queue: " + deque);
        System.out.println("Poll: " + deque.poll());
        System.out.println("After poll: " + deque);
        
        // As stack (LIFO)
        deque.clear();
        deque.push("Bottom");
        deque.push("Middle");
        deque.push("Top");
        System.out.println("\nAs stack: " + deque);
        System.out.println("Pop: " + deque.pop());
        System.out.println("After pop: " + deque);
        
        // Deque operations
        deque.addFirst("New First");
        deque.addLast("New Last");
        System.out.println("After addFirst/addLast: " + deque);
        
        
        System.out.println("\n========== Part 6: Iterators ==========\n");
        
        List<String> iteratorList = new ArrayList<>(Arrays.asList("A", "B", "C", "D", "E"));
        
        // ----- 6.1 Iterator (can remove) -----
        System.out.println("--- Iterator ---");
        Iterator<String> iterator = iteratorList.iterator();
        while (iterator.hasNext()) {
            String element = iterator.next();
            System.out.print(element + " ");
            if (element.equals("C")) {
                iterator.remove();
            }
        }
        System.out.println("\nAfter removal: " + iteratorList);
        
        // ----- 6.2 ListIterator (bidirectional, can add/set) -----
        System.out.println("\n--- ListIterator ---");
        ListIterator<String> listIterator = iteratorList.listIterator();
        
        System.out.println("Forward traversal:");
        while (listIterator.hasNext()) {
            System.out.print(listIterator.next() + " ");
        }
        
        System.out.println("\nBackward traversal:");
        while (listIterator.hasPrevious()) {
            System.out.print(listIterator.previous() + " ");
        }
        
        // Modifying with ListIterator
        listIterator = iteratorList.listIterator();
        while (listIterator.hasNext()) {
            String val = listIterator.next();
            if (val.equals("B")) {
                listIterator.set("BB");
            }
            if (val.equals("D")) {
                listIterator.add("DD");
            }
        }
        System.out.println("\nAfter modifications: " + iteratorList);
        
        // ----- 6.3 Enumeration (legacy) -----
        System.out.println("\n--- Enumeration (legacy) ---");
        Vector<String> vector2 = new Vector<>(Arrays.asList("X", "Y", "Z"));
        Enumeration<String> enumeration = vector2.elements();
        while (enumeration.hasMoreElements()) {
            System.out.print(enumeration.nextElement() + " ");
        }
        System.out.println();
        
        // ----- 6.4 Spliterator (for parallel processing) -----
        System.out.println("\n--- Spliterator ---");
        List<Integer> spliteratorList = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);
        Spliterator<Integer> spliterator1 = spliteratorList.spliterator();
        Spliterator<Integer> spliterator2 = spliterator1.trySplit();
        
        System.out.println("First half:");
        if (spliterator1 != null) {
            spliterator1.forEachRemaining(n -> System.out.print(n + " "));
        }
        System.out.println("\nSecond half:");
        if (spliterator2 != null) {
            spliterator2.forEachRemaining(n -> System.out.print(n + " "));
        }
        System.out.println();
        
        
        System.out.println("\n========== Part 7: Sorting with Comparable & Comparator ==========\n");
        
        List<Student> students = new ArrayList<>();
        students.add(new Student("Ali", 25, 85.5));
        students.add(new Student("Reza", 22, 92.0));
        students.add(new Student("Sara", 24, 88.5));
        students.add(new Student("Neda", 23, 79.0));
        students.add(new Student("Mohammad", 26, 91.0));
        
        // ----- 7.1 Natural ordering (Comparable) - by name -----
        System.out.println("--- Natural ordering (by name) ---");
        Collections.sort(students);
        for (Student s : students) {
            System.out.println(s);
        }
        
        // ----- 7.2 Comparator - by age -----
        System.out.println("\n--- Comparator: by age ---");
        students.sort(Comparator.comparingInt(Student::getAge));
        for (Student s : students) {
            System.out.println(s);
        }
        
        // ----- 7.3 Comparator - by grade (reverse) -----
        System.out.println("\n--- Comparator: by grade (descending) ---");
        students.sort(Comparator.comparingDouble(Student::getGrade).reversed());
        for (Student s : students) {
            System.out.println(s);
        }
        
        // ----- 7.4 Multiple comparators -----
        System.out.println("\n--- Multiple comparators (by age, then by name) ---");
        students.sort(Comparator.comparingInt(Student::getAge).thenComparing(Student::getName));
        for (Student s : students) {
            System.out.println(s);
        }
        
        // ----- 7.5 Comparator with null handling -----
        System.out.println("\n--- Comparator with null handling ---");
        List<String> namesWithNull = new ArrayList<>(Arrays.asList("Banana", null, "Apple", null, "Cherry"));
        namesWithNull.sort(Comparator.nullsLast(Comparator.naturalOrder()));
        System.out.println("nullsLast: " + namesWithNull);
        
        namesWithNull.sort(Comparator.nullsFirst(Comparator.naturalOrder()));
        System.out.println("nullsFirst: " + namesWithNull);
        
        
        System.out.println("\n========== Part 8: Collections Utility Methods ==========\n");
        
        List<Integer> numbers = new ArrayList<>(Arrays.asList(5, 2, 8, 1, 9, 3, 7, 4, 6));
        
        // ----- 8.1 Sorting -----
        System.out.println("--- Sorting ---");
        Collections.sort(numbers);
        System.out.println("Sorted: " + numbers);
        
        // ----- 8.2 Reverse -----
        Collections.reverse(numbers);
        System.out.println("Reversed: " + numbers);
        
        // ----- 8.3 Shuffle -----
        Collections.shuffle(numbers);
        System.out.println("Shuffled: " + numbers);
        
        // ----- 8.4 Binary search (list must be sorted) -----
        Collections.sort(numbers);
        int index = Collections.binarySearch(numbers, 5);
        System.out.println("Binary search for 5: " + index);
        
        // ----- 8.5 Min and Max -----
        System.out.println("Min: " + Collections.min(numbers));
        System.out.println("Max: " + Collections.max(numbers));
        
        // ----- 8.6 Frequency -----
        List<Integer> withDuplicates = Arrays.asList(1, 2, 2, 3, 3, 3, 4);
        System.out.println("Frequency of 3: " + Collections.frequency(withDuplicates, 3));
        
        // ----- 8.7 Copy -----
        List<Integer> dest = new ArrayList<>(Arrays.asList(new Integer[numbers.size()]));
        Collections.copy(dest, numbers);
        System.out.println("Copied list: " + dest);
        
        // ----- 8.8 Fill -----
        Collections.fill(dest, 0);
        System.out.println("Filled with zeros: " + dest);
        
        // ----- 8.9 Replace all -----
        List<String> words = new ArrayList<>(Arrays.asList("a", "b", "c", "a", "b", "a"));
        Collections.replaceAll(words, "a", "z");
        System.out.println("After replaceAll: " + words);
        
        // ----- 8.10 Swap -----
        Collections.swap(words, 0, 2);
        System.out.println("After swap: " + words);
        
        // ----- 8.11 Rotate -----
        Collections.rotate(words, 2);
        System.out.println("After rotate: " + words);
        
        // ----- 8.12 Unmodifiable collections (read-only) -----
        System.out.println("\n--- Unmodifiable collections ---");
        List<String> unmodifiableList = Collections.unmodifiableList(words);
        System.out.println("Unmodifiable list: " + unmodifiableList);
        // unmodifiableList.add("x");  // Throws UnsupportedOperationException
        
        // ----- 8.13 Synchronized collections (thread-safe wrappers) -----
        System.out.println("\n--- Synchronized collections ---");
        List<Integer> syncList = Collections.synchronizedList(new ArrayList<>());
        Map<String, Integer> syncMap = Collections.synchronizedMap(new HashMap<>());
        Set<String> syncSet = Collections.synchronizedSet(new HashSet<>());
        System.out.println("Synchronized collections created");
        
        
        System.out.println("\n========== Part 9: Generics ==========\n");
        
        // ----- 9.1 Generic class -----
        System.out.println("--- Generic class ---");
        Box<String> stringBox = new Box<>("Hello");
        Box<Integer> integerBox = new Box<>(123);
        System.out.println("String Box: " + stringBox.getItem());
        System.out.println("Integer Box: " + integerBox.getItem());
        
        // ----- 9.2 Generic method -----
        System.out.println("\n--- Generic method ---");
        String[] stringArray = {"A", "B", "C"};
        Integer[] intArray = {1, 2, 3, 4};
        
        System.out.print("First element of stringArray: ");
        printFirst(stringArray);
        System.out.print("First element of intArray: ");
        printFirst(intArray);
        
        // ----- 9.3 Bounded type parameters -----
        System.out.println("\n--- Bounded type parameters ---");
        NumberBox<Integer> intNumberBox = new NumberBox<>(100);
        NumberBox<Double> doubleNumberBox = new NumberBox<>(99.99);
        // NumberBox<String> stringNumberBox = new NumberBox<>("x");  // Compile error!
        System.out.println("Integer NumberBox: " + intNumberBox.getNumber());
        System.out.println("Double NumberBox: " + doubleNumberBox.getNumber());
        
        // ----- 9.4 Wildcards (? extends, ? super) -----
        System.out.println("\n--- Wildcards ---");
        List<Integer> ints = Arrays.asList(1, 2, 3);
        List<Double> doubles = Arrays.asList(1.1, 2.2, 3.3);
        List<Number> numbers2 = new ArrayList<>();
        
        printNumbers(ints);    // ? extends Number - can read
        printNumbers(doubles);
        
        addNumbers(numbers2);   // ? super Integer - can write
        System.out.println("After addNumbers: " + numbers2);
        
        // ----- 9.5 Generic interface -----
        System.out.println("\n--- Generic interface ---");
        Pair<String, Integer> pair = new OrderedPair<>("Age", 25);
        System.out.println("Key: " + pair.getKey() + ", Value: " + pair.getValue());
        
        // ----- 9.6 Type erasure demonstration -----
        System.out.println("\n--- Type erasure ---");
        List<String> stringList = new ArrayList<>();
        List<Integer> integerList = new ArrayList<>();
        System.out.println("Same class? " + stringList.getClass().equals(integerList.getClass()));
        System.out.println("Both are ArrayList.class: " + (stringList.getClass() == integerList.getClass()));
        
        
        System.out.println("\n========== Part 10: Practical Examples ==========\n");
        
        // ----- 10.1 Word frequency counter -----
        System.out.println("--- Word Frequency Counter ---");
        String text = "the quick brown fox jumps over the lazy dog the fox";
        Map<String, Integer> frequency = wordFrequency(text);
        System.out.println("Word frequencies: " + frequency);
        
        // ----- 10.2 Find duplicates in list -----
        System.out.println("\n--- Find duplicates ---");
        List<Integer> data = Arrays.asList(1, 2, 3, 2, 4, 5, 3, 6, 1);
        Set<Integer> duplicates = findDuplicates(data);
        System.out.println("Duplicates: " + duplicates);
        
        // ----- 10.3 Merge two maps -----
        System.out.println("\n--- Merge maps ---");
        Map<String, Integer> map1 = new HashMap<>();
        map1.put("A", 1);
        map1.put("B", 2);
        map1.put("C", 3);
        
        Map<String, Integer> map2 = new HashMap<>();
        map2.put("B", 4);
        map2.put("C", 5);
        map2.put("D", 6);
        
        Map<String, Integer> merged = mergeMaps(map1, map2);
        System.out.println("Merged map: " + merged);
        
        // ----- 10.4 Sort map by values -----
        System.out.println("\n--- Sort map by values ---");
        Map<String, Integer> unsortedMap = new HashMap<>();
        unsortedMap.put("Apple", 95);
        unsortedMap.put("Banana", 65);
        unsortedMap.put("Cherry", 85);
        unsortedMap.put("Date", 75);
        
        Map<String, Integer> sortedByValue = sortByValue(unsortedMap);
        System.out.println("Sorted by value: " + sortedByValue);
        
        // ----- 10.5 LRU Cache using LinkedHashMap -----
        System.out.println("\n--- LRU Cache (size 3) ---");
        LRUCache<String, Integer> cache = new LRUCache<>(3);
        cache.put("A", 1);
        cache.put("B", 2);
        cache.put("C", 3);
        System.out.println("Cache: " + cache);
        
        cache.get("A");
        System.out.println("After accessing A: " + cache);
        
        cache.put("D", 4);
        System.out.println("After adding D (B should be evicted): " + cache);
        
        // ----- 10.6 Group objects by attribute -----
        System.out.println("\n--- Group by age ---");
        Map<Integer, List<Student>> studentsByAge = groupByAge(students);
        for (Map.Entry<Integer, List<Student>> entry : studentsByAge.entrySet()) {
            System.out.println("Age " + entry.getKey() + ": " + entry.getValue());
        }
        
        System.out.println("\n✅ Collections_Generics file executed successfully!");
    }
    
    // ==================== Helper Methods ====================
    
    // Generic method example
    public static <T> void printFirst(T[] array) {
        if (array.length > 0) {
            System.out.println(array[0]);
        }
    }
    
    // Wildcard examples
    public static void printNumbers(List<? extends Number> list) {
        for (Number n : list) {
            System.out.print(n + " ");
        }
        System.out.println();
    }
    
    public static void addNumbers(List<? super Integer> list) {
        list.add(10);
        list.add(20);
        list.add(30);
    }
    
    // Practical methods
    public static Map<String, Integer> wordFrequency(String text) {
        Map<String, Integer> freq = new HashMap<>();
        String[] words = text.toLowerCase().split("\\W+");
        for (String word : words) {
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }
        return freq;
    }
    
    public static <T> Set<T> findDuplicates(Collection<T> collection) {
        Set<T> seen = new HashSet<>();
        Set<T> duplicates = new HashSet<>();
        for (T item : collection) {
            if (!seen.add(item)) {
                duplicates.add(item);
            }
        }
        return duplicates;
    }
    
    public static <K, V> Map<K, V> mergeMaps(Map<K, V> map1, Map<K, V> map2) {
        Map<K, V> result = new HashMap<>(map1);
        for (Map.Entry<K, V> entry : map2.entrySet()) {
            result.merge(entry.getKey(), entry.getValue(), (v1, v2) -> v2);
        }
        return result;
    }
    
    public static <K, V extends Comparable<V>> Map<K, V> sortByValue(Map<K, V> map) {
        List<Map.Entry<K, V>> entries = new ArrayList<>(map.entrySet());
        entries.sort(Map.Entry.comparingByValue());
        
        Map<K, V> result = new LinkedHashMap<>();
        for (Map.Entry<K, V> entry : entries) {
            result.put(entry.getKey(), entry.getValue());
        }
        return result;
    }
    
    public static Map<Integer, List<Student>> groupByAge(List<Student> students) {
        return students.stream().collect(Collectors.groupingBy(Student::getAge));
    }
}

// ==================== Generic Classes ====================

class Box<T> {
    private T item;
    
    public Box(T item) {
        this.item = item;
    }
    
    public T getItem() {
        return item;
    }
    
    public void setItem(T item) {
        this.item = item;
    }
}

class NumberBox<T extends Number> {
    private T number;
    
    public NumberBox(T number) {
        this.number = number;
    }
    
    public T getNumber() {
        return number;
    }
}

// Generic interface
interface Pair<K, V> {
    K getKey();
    V getValue();
}

class OrderedPair<K, V> implements Pair<K, V> {
    private K key;
    private V value;
    
    public OrderedPair(K key, V value) {
        this.key = key;
        this.value = value;
    }
    
    @Override
    public K getKey() {
        return key;
    }
    
    @Override
    public V getValue() {
        return value;
    }
}

// ==================== Student Class with Comparable ====================

class Student implements Comparable<Student> {
    private String name;
    private int age;
    private double grade;
    
    public Student(String name, int age, double grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }
    
    public String getName() { return name; }
    public int getAge() { return age; }
    public double getGrade() { return grade; }
    
    @Override
    public int compareTo(Student other) {
        return this.name.compareTo(other.name);
    }
    
    @Override
    public String toString() {
        return String.format("Student{name='%s', age=%d, grade=%.1f}", name, age, grade);
    }
}

// ==================== LRU Cache Implementation ====================

class LRUCache<K, V> extends LinkedHashMap<K, V> {
    private final int maxSize;
    
    public LRUCache(int maxSize) {
        super(16, 0.75f, true);  // accessOrder = true
        this.maxSize = maxSize;
    }
    
    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > maxSize;
    }
}
