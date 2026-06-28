// ======================================================
// File: 09_Streams_Lambda.java
// Topics: Lambda Expressions, Functional Interfaces, Stream API,
//         filter, map, reduce, collect, sorted, forEach, Optional
// ======================================================

import java.util.*;
import java.util.stream.*;
import java.util.function.*;

public class Streams_Lambda {
    
    public static void main(String[] args) {
        
        System.out.println("========== Part 1: Lambda Expressions ==========\n");
        
        // ----- 1.1 Lambda syntax examples -----
        
        // No parameters
        Runnable r1 = () -> System.out.println("Lambda with no parameters");
        r1.run();
        
        // One parameter (parentheses optional)
        Function<Integer, Integer> square = x -> x * x;
        System.out.println("Square of 5: " + square.apply(5));
        
        // Multiple parameters
        BinaryOperator<Integer> add = (a, b) -> a + b;
        System.out.println("Sum of 10 and 20: " + add.apply(10, 20));
        
        // Multiple lines - need braces and return
        BinaryOperator<Integer> multiply = (a, b) -> {
            int result = a * b;
            return result;
        };
        System.out.println("Product of 6 and 7: " + multiply.apply(6, 7));
        
        // ----- 1.2 Lambda with custom functional interface -----
        Greeting greeting = (name) -> "Hello, " + name + "!";
        System.out.println(greeting.sayHello("Ali"));
        
        Calculator calc = (x, y) -> x / y;
        System.out.println("Division: " + calc.compute(10, 2));
        
        // ----- 1.3 Method references (shorthand for lambdas) -----
        List<String> names = Arrays.asList("Ali", "Sara", "Reza");
        
        // Instance method reference
        names.forEach(System.out::println);
        
        // Static method reference
        Function<String, Integer> parseInt = Integer::parseInt;
        System.out.println("Parsed: " + parseInt.apply("123"));
        
        // Constructor reference
        Supplier<ArrayList<String>> listSupplier = ArrayList::new;
        ArrayList<String> newList = listSupplier.get();
        newList.add("New item");
        System.out.println("Constructor reference result: " + newList);
        
        
        System.out.println("\n========== Part 2: Stream Basics ==========\n");
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        // ----- 2.1 Creating streams -----
        Stream<Integer> stream1 = numbers.stream();           // Sequential stream
        Stream<Integer> stream2 = numbers.parallelStream();   // Parallel stream
        Stream<String> stream3 = Stream.of("a", "b", "c");    // Of values
        Stream<Integer> stream4 = Stream.iterate(0, n -> n + 2).limit(10);  // Infinite stream
        Stream<Double> stream5 = Stream.generate(Math::random).limit(5);    // Generate
        
        // ----- 2.2 forEach (terminal operation) -----
        System.out.print("forEach: ");
        numbers.stream().forEach(n -> System.out.print(n + " "));
        System.out.println();
        
        // ----- 2.3 count (terminal) -----
        long count = numbers.stream().count();
        System.out.println("Count: " + count);
        
        
        System.out.println("\n========== Part 3: filter() ==========\n");
        
        // ----- 3.1 Basic filter -----
        List<Integer> evenNumbers = numbers.stream()
            .filter(n -> n % 2 == 0)
            .collect(Collectors.toList());
        System.out.println("Even numbers: " + evenNumbers);
        
        // ----- 3.2 Multiple filters -----
        List<Integer> result = numbers.stream()
            .filter(n -> n > 5)
            .filter(n -> n % 2 == 0)
            .collect(Collectors.toList());
        System.out.println("Numbers > 5 and even: " + result);
        
        // ----- 3.3 Filter with objects -----
        List<Person> people = Arrays.asList(
            new Person("Ali", 25),
            new Person("Sara", 30),
            new Person("Reza", 18),
            new Person("Neda", 22),
            new Person("Mohammad", 35)
        );
        
        List<Person> adults = people.stream()
            .filter(p -> p.getAge() >= 18)
            .collect(Collectors.toList());
        System.out.println("Adults: " + adults.stream().map(Person::getName).collect(Collectors.toList()));
        
        // ----- 3.4 filter with not (Predicate.not) -----
        List<Integer> oddNumbers = numbers.stream()
            .filter(Predicate.not(n -> n % 2 == 0))
            .collect(Collectors.toList());
        System.out.println("Odd numbers: " + oddNumbers);
        
        
        System.out.println("\n========== Part 4: map() ==========\n");
        
        // ----- 4.1 Basic mapping -----
        List<Integer> squares = numbers.stream()
            .map(n -> n * n)
            .collect(Collectors.toList());
        System.out.println("Squares: " + squares);
        
        // ----- 4.2 Mapping to different type -----
        List<String> numberStrings = numbers.stream()
            .map(n -> "Number: " + n)
            .collect(Collectors.toList());
        System.out.println("Mapped to strings: " + numberStrings);
        
        // ----- 4.3 map with objects -----
        List<String> namesList = people.stream()
            .map(Person::getName)
            .collect(Collectors.toList());
        System.out.println("Names: " + namesList);
        
        // ----- 4.4 mapToInt, mapToDouble, mapToLong -----
        int sumOfAges = people.stream()
            .mapToInt(Person::getAge)
            .sum();
        System.out.println("Sum of all ages: " + sumOfAges);
        
        double averageAge = people.stream()
            .mapToInt(Person::getAge)
            .average()
            .orElse(0);
        System.out.println("Average age: " + averageAge);
        
        
        System.out.println("\n========== Part 5: flatMap() ==========\n");
        
        // ----- 5.1 Flattening nested lists -----
        List<List<Integer>> nestedList = Arrays.asList(
            Arrays.asList(1, 2, 3),
            Arrays.asList(4, 5),
            Arrays.asList(6, 7, 8, 9)
        );
        
        List<Integer> flatList = nestedList.stream()
            .flatMap(list -> list.stream())
            .collect(Collectors.toList());
        System.out.println("Flattened list: " + flatList);
        
        // ----- 5.2 flatMap with strings -----
        List<String> words = Arrays.asList("Hello", "World");
        List<String> letters = words.stream()
            .flatMap(word -> Arrays.stream(word.split("")))
            .distinct()
            .collect(Collectors.toList());
        System.out.println("Distinct letters: " + letters);
        
        // ----- 5.3 flatMap with objects -----
        class Team {
            String name;
            List<String> players;
            Team(String name, List<String> players) {
                this.name = name;
                this.players = players;
            }
        }
        
        List<Team> teams = Arrays.asList(
            new Team("A", Arrays.asList("Player1", "Player2")),
            new Team("B", Arrays.asList("Player3", "Player4", "Player5"))
        );
        
        List<String> allPlayers = teams.stream()
            .flatMap(team -> team.players.stream())
            .collect(Collectors.toList());
        System.out.println("All players: " + allPlayers);
        
        
        System.out.println("\n========== Part 6: sorted() ==========\n");
        
        // ----- 6.1 Natural order -----
        List<Integer> unsorted = Arrays.asList(5, 2, 8, 1, 9, 3);
        List<Integer> sorted = unsorted.stream()
            .sorted()
            .collect(Collectors.toList());
        System.out.println("Natural order: " + sorted);
        
        // ----- 6.2 Reverse order -----
        List<Integer> reverseSorted = unsorted.stream()
            .sorted(Comparator.reverseOrder())
            .collect(Collectors.toList());
        System.out.println("Reverse order: " + reverseSorted);
        
        // ----- 6.3 Custom comparator -----
        List<Person> sortedByAge = people.stream()
            .sorted(Comparator.comparingInt(Person::getAge))
            .collect(Collectors.toList());
        System.out.println("Sorted by age: " + sortedByAge.stream().map(Person::getName).collect(Collectors.toList()));
        
        // ----- 6.4 Multiple comparators -----
        List<Person> sortedMultiple = people.stream()
            .sorted(Comparator.comparing(Person::getAge).thenComparing(Person::getName))
            .collect(Collectors.toList());
        System.out.println("Sorted by age then name: " + sortedMultiple);
        
        
        System.out.println("\n========== Part 7: limit() and skip() ==========\n");
        
        // ----- 7.1 limit - first n elements -----
        List<Integer> first5 = numbers.stream()
            .limit(5)
            .collect(Collectors.toList());
        System.out.println("First 5: " + first5);
        
        // ----- 7.2 skip - discard first n elements -----
        List<Integer> afterSkip = numbers.stream()
            .skip(5)
            .collect(Collectors.toList());
        System.out.println("After skipping 5: " + afterSkip);
        
        // ----- 7.3 Combining limit and skip (pagination) -----
        List<Integer> page2 = numbers.stream()
            .skip(3)
            .limit(3)
            .collect(Collectors.toList());
        System.out.println("Page 2 (3 items, skip 3): " + page2);
        
        
        System.out.println("\n========== Part 8: distinct() ==========\n");
        
        List<Integer> withDuplicates = Arrays.asList(1, 2, 2, 3, 3, 3, 4, 5, 5);
        List<Integer> withoutDuplicates = withDuplicates.stream()
            .distinct()
            .collect(Collectors.toList());
        System.out.println("Without duplicates: " + withoutDuplicates);
        
        
        System.out.println("\n========== Part 9: reduce() ==========\n");
        
        // ----- 9.1 Sum using reduce -----
        int sum = numbers.stream()
            .reduce(0, (a, b) -> a + b);
        System.out.println("Sum using reduce: " + sum);
        
        // ----- 9.2 Max using reduce -----
        Optional<Integer> max = numbers.stream()
            .reduce((a, b) -> a > b ? a : b);
        System.out.println("Max using reduce: " + max.orElse(0));
        
        // ----- 9.3 Product using reduce -----
        int product = numbers.stream()
            .reduce(1, (a, b) -> a * b);
        System.out.println("Product of 1-5: " + Stream.of(1, 2, 3, 4, 5).reduce(1, (a, b) -> a * b));
        
        // ----- 9.4 String concatenation -----
        List<String> fruits = Arrays.asList("Apple", "Banana", "Cherry");
        String concatenated = fruits.stream()
            .reduce("", (a, b) -> a + ", " + b);
        System.out.println("Concatenated: " + concatenated);
        
        
        System.out.println("\n========== Part 10: collect() ==========\n");
        
        // ----- 10.1 Collect to List -----
        List<Integer> listCollect = numbers.stream()
            .filter(n -> n > 5)
            .collect(Collectors.toList());
        System.out.println("Collect to List: " + listCollect);
        
        // ----- 10.2 Collect to Set -----
        Set<Integer> setCollect = numbers.stream()
            .filter(n -> n % 2 == 0)
            .collect(Collectors.toSet());
        System.out.println("Collect to Set: " + setCollect);
        
        // ----- 10.3 Collect to specific collection -----
        TreeSet<Integer> treeSet = numbers.stream()
            .filter(n -> n > 3)
            .collect(Collectors.toCollection(TreeSet::new));
        System.out.println("Collect to TreeSet: " + treeSet);
        
        // ----- 10.4 Collect to Map -----
        Map<String, Integer> nameAgeMap = people.stream()
            .collect(Collectors.toMap(Person::getName, Person::getAge));
        System.out.println("Collect to Map: " + nameAgeMap);
        
        // ----- 10.5 Grouping by -----
        Map<String, List<Person>> groupedByFirstLetter = people.stream()
            .collect(Collectors.groupingBy(p -> p.getName().substring(0, 1)));
        System.out.println("Grouped by first letter: " + groupedByFirstLetter.keySet());
        
        // ----- 10.6 Partitioning by (splits into two groups) -----
        Map<Boolean, List<Person>> partitioned = people.stream()
            .collect(Collectors.partitioningBy(p -> p.getAge() >= 25));
        System.out.println("Age >= 25: " + partitioned.get(true).size());
        System.out.println("Age < 25: " + partitioned.get(false).size());
        
        // ----- 10.7 Joining strings -----
        String joinedNames = people.stream()
            .map(Person::getName)
            .collect(Collectors.joining(", ", "[", "]"));
        System.out.println("Joined names: " + joinedNames);
        
        // ----- 10.8 Summarizing (statistics) -----
        IntSummaryStatistics stats = numbers.stream()
            .collect(Collectors.summarizingInt(Integer::intValue));
        System.out.println("Statistics: " + stats);
        System.out.println("  Sum: " + stats.getSum());
        System.out.println("  Average: " + stats.getAverage());
        System.out.println("  Min: " + stats.getMin());
        System.out.println("  Max: " + stats.getMax());
        
        
        System.out.println("\n========== Part 11: Optional ==========\n");
        
        // ----- 11.1 Creating Optional -----
        Optional<String> optionalPresent = Optional.of("Hello");
        Optional<String> optionalEmpty = Optional.empty();
        Optional<String> optionalNullable = Optional.ofNullable(null);
        
        // ----- 11.2 Checking presence -----
        System.out.println("isPresent: " + optionalPresent.isPresent());
        System.out.println("isEmpty: " + optionalEmpty.isEmpty());
        
        // ----- 11.3 ifPresent -----
        optionalPresent.ifPresent(s -> System.out.println("Value: " + s));
        
        // ----- 11.4 orElse (provide default) -----
        String value1 = optionalEmpty.orElse("Default Value");
        System.out.println("orElse: " + value1);
        
        // ----- 11.5 orElseGet (supplier for default) -----
        String value2 = optionalEmpty.orElseGet(() -> "Generated Default");
        System.out.println("orElseGet: " + value2);
        
        // ----- 11.6 orElseThrow -----
        try {
            String value3 = optionalEmpty.orElseThrow(() -> new RuntimeException("No value!"));
        } catch (Exception e) {
            System.out.println("orElseThrow exception: " + e.getMessage());
        }
        
        // ----- 11.7 map with Optional -----
        Optional<Integer> length = optionalPresent.map(String::length);
        System.out.println("String length: " + length.orElse(0));
        
        // ----- 11.8 filter with Optional -----
        Optional<String> filtered = optionalPresent.filter(s -> s.length() > 3);
        System.out.println("Filtered (length > 3): " + filtered.orElse("None"));
        
        // ----- 11.9 flatMap with Optional -----
        Optional<String> flatMapped = optionalPresent.flatMap(s -> Optional.of(s + " World"));
        System.out.println("flatMap result: " + flatMapped.orElse("None"));
        
        // ----- 11.10 Practical example: avoiding null checks -----
        String name = null;
        String safeName = Optional.ofNullable(name).orElse("Unknown");
        System.out.println("Safe name: " + safeName);
        
        
        System.out.println("\n========== Part 12: Stream Pipeline Examples ==========\n");
        
        // ----- 12.1 Complex pipeline -----
        List<String> resultPipeline = people.stream()
            .filter(p -> p.getAge() >= 20)
            .map(Person::getName)
            .filter(name1 -> name1.startsWith("A") || name1.startsWith("S"))
            .sorted()
            .collect(Collectors.toList());
        System.out.println("Complex pipeline result: " + resultPipeline);
        
        // ----- 12.2 Find first even number > 5 -----
        Optional<Integer> found = numbers.stream()
            .filter(n -> n > 5)
            .filter(n -> n % 2 == 0)
            .findFirst();
        System.out.println("First even > 5: " + found.orElse(-1));
        
        // ----- 12.3 Check if any match -----
        boolean anyGreaterThan8 = numbers.stream().anyMatch(n -> n > 8);
        boolean allLessThan20 = numbers.stream().allMatch(n -> n < 20);
        boolean noneNegative = numbers.stream().noneMatch(n -> n < 0);
        System.out.println("
