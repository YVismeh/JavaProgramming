// ======================================================
// File: 04_Methods.java
// Topics: Methods (Functions), Access Modifiers, Return Types, Parameters, Overloading, Recursion
// ======================================================

public class Methods {
    
    // ==================== Part 1: Method Basics ====================
    
    public static void main(String[] args) {
        
        System.out.println("========== Part 1: Method Basics ==========\n");
        
        // ----- 1.1 Calling methods -----
        
        // Calling a void method (no return value)
        printWelcomeMessage();
        
        // Calling a method with return value
        int sum = add(10, 20);
        System.out.println("Sum of 10 and 20: " + sum);
        
        // Calling method with different parameter types
        double product = multiply(5.5, 3);
        System.out.println("Product: " + product);
        
        // ----- 1.2 Using return values in expressions -----
        int result = add(5, add(3, 2));  // nested method calls
        System.out.println("Nested add result: " + result);
        
        // ----- 1.3 Method with String parameters -----
        String fullName = getFullName("Ali", "Rezaei");
        System.out.println("Full name: " + fullName);
        
        // ----- 1.4 Method with boolean return -----
        boolean isEven = checkEven(7);
        System.out.println("Is 7 even? " + isEven);
        
        
        // ==================== Part 2: Method Overloading ====================
        
        System.out.println("\n========== Part 2: Method Overloading ==========\n");
        
        // Same method name, different parameters
        System.out.println("add(int, int): " + add(5, 10));
        System.out.println("add(int, int, int): " + add(5, 10, 15));
        System.out.println("add(double, double): " + add(3.5, 2.5));
        System.out.println("add(String, String): " + add("Hello ", "World"));
        
        // Overloaded area methods
        System.out.println("Area of square (5): " + area(5));
        System.out.println("Area of rectangle (4, 6): " + area(4, 6));
        System.out.println("Area of circle (3.0): " + area(3.0));
        
        
        // ==================== Part 3: Access Modifiers Demo ====================
        
        System.out.println("\n========== Part 3: Access Modifiers ==========\n");
        
        AccessDemo demo = new AccessDemo();
        
        // public - accessible anywhere
        demo.publicMethod();
        
        // protected - accessible in same package or subclasses
        demo.protectedMethod();
        
        // default (no modifier) - accessible in same package only
        demo.defaultMethod();
        
        // private - NOT accessible outside the class (commented out would cause error)
        // demo.privateMethod();  // ERROR!
        
        // Using getter to access private field
        demo.setPrivateData(100);
        System.out.println("Private data via getter: " + demo.getPrivateData());
        
        
        // ==================== Part 4: Pass by Value ====================
        
        System.out.println("\n========== Part 4: Pass by Value ==========\n");
        
        // Primitive types - value is copied
        int originalInt = 10;
        System.out.println("Before modifyPrimitive: " + originalInt);
        modifyPrimitive(originalInt);
        System.out.println("After modifyPrimitive: " + originalInt + " (unchanged!)");
        
        // Reference types - reference is copied (object content can change)
        int[] originalArray = {1, 2, 3};
        System.out.print("Before modifyArray: ");
        printArray(originalArray);
        modifyArray(originalArray);
        System.out.print("After modifyArray: ");
        printArray(originalArray);
        System.out.println("(Array content changed!)");
        
        // String is immutable
        String originalString = "Hello";
        System.out.println("\nBefore modifyString: " + originalString);
        modifyString(originalString);
        System.out.println("After modifyString: " + originalString + " (unchanged!)");
        
        
        // ==================== Part 5: Variable Arguments (Varargs) ====================
        
        System.out.println("\n========== Part 5: Varargs ==========\n");
        
        System.out.println("Sum of 2, 3: " + sumVarargs(2, 3));
        System.out.println("Sum of 1, 2, 3, 4: " + sumVarargs(1, 2, 3, 4));
        System.out.println("Sum of 5 numbers: " + sumVarargs(10, 20, 30, 40, 50));
        System.out.println("Sum of none: " + sumVarargs());
        
        printMultiple("Prefix:", "A", "B", "C", "D");
        
        
        // ==================== Part 6: Recursion ====================
        
        System.out.println("\n========== Part 6: Recursion ==========\n");
        
        // ----- 6.1 Factorial using recursion -----
        int fact5 = factorial(5);
        System.out.println("Factorial of 5: " + fact5);
        
        // ----- 6.2 Fibonacci using recursion -----
        System.out.print("Fibonacci sequence (first 10): ");
        for (int i = 0; i < 10; i++) {
            System.out.print(fibonacci(i) + " ");
        }
        System.out.println();
        
        // ----- 6.3 Sum of numbers from 1 to n using recursion -----
        int sumTo10 = sumRecursive(10);
        System.out.println("Sum of 1 to 10: " + sumTo10);
        
        // ----- 6.4 Power using recursion -----
        int powerResult = power(2, 5);
        System.out.println("2^5 = " + powerResult);
        
        // ----- 6.5 Palindrome check using recursion -----
        String testStr = "racecar";
        boolean isPal = isPalindrome(testStr, 0, testStr.length() - 1);
        System.out.println("Is '" + testStr + "' palindrome? " + isPal);
        
        // ----- 6.6 GCD (Greatest Common Divisor) using recursion -----
        int gcdResult = gcd(48, 18);
        System.out.println("GCD of 48 and 18: " + gcdResult);
        
        // ----- 6.7 Tower of Hanoi (classic recursion problem) -----
        System.out.println("\nTower of Hanoi with 3 disks:");
        towerOfHanoi(3, 'A', 'C', 'B');
        
        // ----- 6.8 Recursion vs Iteration comparison -----
        System.out.println("\nComparison (n=40):");
        long startTime, endTime;
        
        // Fibonacci iterative
        startTime = System.nanoTime();
        long fibIter = fibonacciIterative(40);
        endTime = System.nanoTime();
        System.out.println("Fibonacci iterative: " + fibIter + " in " + (endTime - startTime) + " ns");
        
        // Fibonacci recursive (slow for large numbers)
        startTime = System.nanoTime();
        long fibRec = fibonacci(40);
        endTime = System.nanoTime();
        System.out.println("Fibonacci recursive: " + fibRec + " in " + (endTime - startTime) + " ns");
        
        System.out.println("\n✅ Methods file executed successfully!");
    }
    
    // ==================== Method Definitions ====================
    
    // ----- Void method (no return) -----
    public static void printWelcomeMessage() {
        System.out.println("Welcome to Java Methods Tutorial!");
    }
    
    // ----- Method with parameters and return -----
    public static int add(int a, int b) {
        return a + b;
    }
    
    public static double multiply(double a, int b) {
        return a * b;
    }
    
    public static String getFullName(String firstName, String lastName) {
        return firstName + " " + lastName;
    }
    
    public static boolean checkEven(int number) {
        return number % 2 == 0;
    }
    
    // ----- Method Overloading Examples -----
    
    public static int add(int a, int b, int c) {
        return a + b + c;
    }
    
    public static double add(double a, double b) {
        return a + b;
    }
    
    public static String add(String a, String b) {
        return a + b;
    }
    
    public static int area(int side) {
        return side * side;
    }
    
    public static int area(int length, int width) {
        return length * width;
    }
    
    public static double area(double radius) {
        return Math.PI * radius * radius;
    }
    
    // ----- Pass by Value demonstration methods -----
    
    public static void modifyPrimitive(int num) {
        num = 100;
        System.out.println("Inside modifyPrimitive: " + num);
    }
    
    public static void modifyArray(int[] arr) {
        arr[0] = 999;
        System.out.print("Inside modifyArray: ");
        printArray(arr);
    }
    
    public static void modifyString(String str) {
        str = str + " World";
        System.out.println("Inside modifyString: " + str);
    }
    
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
    
    // ----- Varargs methods -----
    
    public static int sumVarargs(int... numbers) {
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return sum;
    }
    
    public static void printMultiple(String prefix, String... words) {
        System.out.print(prefix + " ");
        for (String word : words) {
            System.out.print(word + " ");
        }
        System.out.println();
    }
    
    // ----- Recursion Methods -----
    
    // Factorial: n! = n * (n-1)!
    public static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;  // Base case
        }
        return n * factorial(n - 1);  // Recursive case
    }
    
    // Fibonacci: F(n) = F(n-1) + F(n-2)
    public static int fibonacci(int n) {
        if (n <= 1) {
            return n;  // Base case
        }
        return fibonacci(n - 1) + fibonacci(n - 2);  // Recursive case
    }
    
    // Sum of numbers from 1 to n
    public static int sumRecursive(int n) {
        if (n == 0) {
            return 0;
        }
        return n + sumRecursive(n - 1);
    }
    
    // Power: base^exponent
    public static int power(int base, int exp) {
        if (exp == 0) {
            return 1;
        }
        if (exp == 1) {
            return base;
        }
        return base * power(base, exp - 1);
    }
    
    // Palindrome check
    public static boolean isPalindrome(String str, int left, int right) {
        if (left >= right) {
            return true;
        }
        if (str.charAt(left) != str.charAt(right)) {
            return false;
        }
        return isPalindrome(str, left + 1, right - 1);
    }
    
    // GCD using Euclidean algorithm
    public static int gcd(int a, int b) {
        if (b == 0) {
            return a;
        }
        return gcd(b, a % b);
    }
    
    // Tower of Hanoi
    public static void towerOfHanoi(int n, char from, char to, char aux) {
        if (n == 1) {
            System.out.println("Move disk 1 from " + from + " to " + to);
            return;
        }
        towerOfHanoi(n - 1, from, aux, to);
        System.out.println("Move disk " + n + " from " + from + " to " + to);
        towerOfHanoi(n - 1, aux, to, from);
    }
    
    // Fibonacci iterative (for comparison)
    public static long fibonacciIterative(int n) {
        if (n <= 1) return n;
        long a = 0, b = 1, c;
        for (int i = 2; i <= n; i++) {
            c = a + b;
            a = b;
            b = c;
        }
        return b;
    }
}

// ==================== Access Modifiers Demo Class ====================

class AccessDemo {
    
    private int privateData;
    int defaultData;           // no modifier = package-private
    protected int protectedData;
    public int publicData;
    
    public void publicMethod() {
        System.out.println("Public method - accessible everywhere");
    }
    
    protected void protectedMethod() {
        System.out.println("Protected method - accessible in same package or subclasses");
    }
    
    void defaultMethod() {
        System.out.println("Default method - accessible in same package only");
    }
    
    private void privateMethod() {
        System.out.println("Private method - accessible only in this class");
    }
    
    // Getter and Setter for private field
    public void setPrivateData(int value) {
        this.privateData = value;
    }
    
    public int getPrivateData() {
        return privateData;
    }
}
