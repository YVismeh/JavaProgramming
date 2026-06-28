// ======================================================
// File: 05_Exception_String.java
// Topics: Exception Handling (try-catch-finally, throw, throws, custom exceptions)
//         String, StringBuilder, StringBuffer (immutability, performance)
// ======================================================

import java.io.*;
import java.util.*;

public class Exception_String {
    
    public static void main(String[] args) {
        
        System.out.println("========== Part 1: Exception Hierarchy ==========\n");
        
        // Exception hierarchy overview (printed as comment)
        // Throwable
        //   ├── Error (OutOfMemoryError, StackOverflowError, etc.) - can't handle
        //   └── Exception
        //         ├── RuntimeException (unchecked) - ArithmeticException, NullPointerException, etc.
        //         └── Checked Exception - IOException, SQLException, etc.
        
        System.out.println("=== Checked vs Unchecked Exceptions ===");
        System.out.println("Checked: Must be handled or declared with throws");
        System.out.println("Unchecked (RuntimeException): Not required to handle");
        
        
        System.out.println("\n========== Part 2: try-catch-finally ==========\n");
        
        // ----- 2.1 Basic try-catch -----
        System.out.println("--- Basic try-catch ---");
        try {
            int result = 10 / 0;
            System.out.println("This line won't execute");
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        System.out.println("Program continues after catch");
        
        // ----- 2.2 try-catch with multiple catches -----
        System.out.println("\n--- Multiple catch blocks ---");
        try {
            int[] arr = new int[3];
            arr[5] = 10;  // ArrayIndexOutOfBoundsException
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("General: " + e.getMessage());
        }
        
        // ----- 2.3 finally block (always executes) -----
        System.out.println("\n--- finally block ---");
        try {
            System.out.println("Inside try");
            // int x = 10 / 0;  // Uncomment to see finally still runs
        } catch (Exception e) {
            System.out.println("Catch: " + e.getMessage());
        } finally {
            System.out.println("Finally always executes");
        }
        
        // ----- 2.4 try with finally (no catch) -----
        System.out.println("\n--- try-finally (no catch) ---");
        try {
            System.out.println("Try block");
        } finally {
            System.out.println("Finally block");
        }
        
        // ----- 2.5 try-catch-finally with return -----
        System.out.println("\n--- Return behavior with finally ---");
        System.out.println("Result: " + testFinally());
        
        // ----- 2.6 Multi-catch (Java 7+) - same handling for multiple exceptions -----
        System.out.println("\n--- Multi-catch (pipe syntax) ---");
        try {
            String str = null;
            str.length();
        } catch (NullPointerException | ArithmeticException e) {
            System.out.println("Caught: " + e.getClass().getSimpleName());
        }
        
        
        System.out.println("\n========== Part 3: Checked Exceptions ==========\n");
        
        // ----- 3.1 Handling checked exception with try-catch -----
        System.out.println("--- Handling checked exception ---");
        try {
            readFile("nonexistent.txt");
        } catch (IOException e) {
            System.out.println("Caught IOException: " + e.getMessage());
        }
        
        // ----- 3.2 Checked exception in method that declares throws -----
        System.out.println("\n--- Calling method that throws checked exception ---");
        try {
            riskyMethod();
        } catch (IOException e) {
            System.out.println("Handled in main: " + e.getMessage());
        }
        
        
        System.out.println("\n========== Part 4: throw (manually throwing exception) ==========\n");
        
        // ----- 4.1 Throwing unchecked exception -----
        System.out.println("--- Throwing unchecked exception ---");
        try {
            validateAge(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Validation failed: " + e.getMessage());
        }
        
        // ----- 4.2 Throwing checked exception -----
        System.out.println("\n--- Throwing checked exception ---");
        try {
            withdrawMoney(100, 50);
        } catch (Exception e) {
            System.out.println("Withdrawal error: " + e.getMessage());
        }
        
        // ----- 4.3 Re-throwing exception -----
        System.out.println("\n--- Re-throwing exception ---");
        try {
            processWithRethrow();
        } catch (Exception e) {
            System.out.println("Caught re-thrown: " + e.getMessage());
        }
        
        
        System.out.println("\n========== Part 5: Custom Exceptions ==========\n");
        
        // ----- 5.1 Custom unchecked exception -----
        System.out.println("--- Custom unchecked exception ---");
        try {
            setTemperature(200);
        } catch (InvalidTemperatureException e) {
            System.out.println("Temperature error: " + e.getMessage());
        }
        
        // ----- 5.2 Custom checked exception -----
        System.out.println("\n--- Custom checked exception ---");
        try {
            registerUser("", "pass123");
        } catch (ValidationException e) {
            System.out.println("Validation error: " + e.getMessage());
            System.out.println("Error code: " + e.getErrorCode());
        }
        
        // ----- 5.3 Custom exception with cause -----
        System.out.println("\n--- Exception chaining ---");
        try {
            outerMethod();
        } catch (BusinessException e) {
            System.out.println("Business error: " + e.getMessage());
            System.out.println("Cause: " + e.getCause().getMessage());
        }
        
        
        System.out.println("\n========== Part 6: try-with-resources (Java 7+) ==========\n");
        
        // ----- 6.1 Automatic resource management -----
        System.out.println("--- try-with-resources ---");
        try (FileReader fr = new FileReader(new File("test.txt"));
             BufferedReader br = new BufferedReader(fr)) {
            // Resources auto-closed even if exception occurs
            System.out.println("Resources opened");
            String line = br.readLine();
        } catch (FileNotFoundException e) {
            System.out.println("File not found (expected)");
        } catch (IOException e) {
            System.out.println("IO error: " + e.getMessage());
        }
        
        // ----- 6.2 Custom AutoCloseable resource -----
        System.out.println("\n--- Custom AutoCloseable ---");
        try (DatabaseConnection conn = new DatabaseConnection()) {
            conn.query("SELECT * FROM users");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // ----- 6.3 Multiple resources -----
        System.out.println("\n--- Multiple resources ---");
        try (ResourceOne r1 = new ResourceOne();
             ResourceTwo r2 = new ResourceTwo()) {
            r1.use();
            r2.use();
        } catch (Exception e) {
            System.out.println("Resource error: " + e.getMessage());
        }
        
        
        System.out.println("\n========== Part 7: Stack Trace and Print Methods ==========\n");
        
        // ----- 7.1 Different ways to print exception -----
        try {
            causeException();
        } catch (Exception e) {
            System.out.println("\n--- toString() ---");
            System.out.println(e.toString());
            
            System.out.println("\n--- getMessage() ---");
            System.out.println(e.getMessage());
            
            System.out.println("\n--- printStackTrace() ---");
            e.printStackTrace(System.out);  // Prints to console
            
            System.out.println("\n--- getStackTrace() array ---");
            StackTraceElement[] elements = e.getStackTrace();
            System.out.println("Stack trace depth: " + elements.length);
            for (StackTraceElement el : elements) {
                System.out.println("  " + el.getClassName() + "." + el.getMethodName() + 
                                   "(" + el.getFileName() + ":" + el.getLineNumber() + ")");
            }
        }
        
        
        System.out.println("\n========== Part 8: Best Practices ==========\n");
        
        // ----- 8.1 Don't swallow exceptions -----
        System.out.println("--- DON'T do this (swallowing) ---");
        try {
            int x = 10 / 0;
        } catch (Exception e) {
            // Empty catch - BAD! Hides the error
            // e.printStackTrace();  // GOOD: at least log it
        }
        
        // ----- 8.2 Use specific exceptions -----
        System.out.println("\n--- Use specific exceptions (not generic Exception) ---");
        try {
            String s = null;
            s.length();
        } catch (NullPointerException e) {  // Specific, not just Exception
            System.out.println("Specific catch is better: " + e.getMessage());
        }
        
        // ----- 8.3 Don't use exceptions for flow control -----
        System.out.println("\n--- DON'T use exceptions for normal flow control ---");
        // BAD:
        try {
            int[] arr = {1, 2, 3};
            for (int i = 0; i < 10; i++) {
                System.out.println(arr[i]);  // Will throw exception
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            // This is bad - use normal loop condition instead
        }
        
        // GOOD: Use normal condition
        int[] arr = {1, 2, 3};
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Good way: " + arr[i]);
        }
        
        
        System.out.println("\n========== Part 9: String ==========\n");
        
        // ----- 9.1 String immutability -----
        System.out.println("--- String is Immutable ---");
        String s1 = "Hello";
        String s2 = s1;
        s1 = s1 + " World";
        System.out.println("s1: " + s1);
        System.out.println("s2: " + s2 + " (unchanged - proves immutability)");
        
        // ----- 9.2 String pool (interned strings) -----
        System.out.println("\n--- String Pool ---");
        String str1 = "Java";
        String str2 = "Java";
        String str3 = new String("Java");
        
        System.out.println("str1 == str2: " + (str1 == str2));  // true - same reference in pool
        System.out.println("str1 == str3: " + (str1 == str3));  // false - different reference
        System.out.println("str1.equals(str3): " + str1.equals(str3));  // true - same content
        
        // ----- 9.3 Common String methods -----
        System.out.println("\n--- Common String Methods ---");
        String text = "  Hello Java World  ";
        System.out.println("Original: '" + text + "'");
        System.out.println("trim(): '" + text.trim() + "'");
        System.out.println("toLowerCase(): " + text.toLowerCase());
        System.out.println("toUpperCase(): " + text.toUpperCase());
        System.out.println("length(): " + text.length());
        System.out.println("charAt(6): " + text.charAt(6));
        System.out.println("substring(2, 7): " + text.substring(2, 7));
        System.out.println("indexOf('Java'): " + text.indexOf("Java"));
        System.out.println("contains('World'): " + text.contains("World"));
        System.out.println("startsWith('  He'): " + text.startsWith("  He"));
        System.out.println("endsWith('ld  '): " + text.endsWith("ld  "));
        System.out.println("replace('o', '0'): " + text.replace('o', '0'));
        System.out.println("replaceAll('\\\\s+', '-'): " + text.trim().replaceAll("\\s+", "-"));
        
        // ----- 9.4 String comparison -----
        System.out.println("\n--- String Comparison ---");
        String a = "Apple";
        String b = "apple";
        System.out.println("equals(): " + a.equals(b));
        System.out.println("equalsIgnoreCase(): " + a.equalsIgnoreCase(b));
        System.out.println("compareTo(): " + a.compareTo(b));  // negative because 'A' < 'a'
        
        // ----- 9.5 String splitting and joining -----
        System.out.println("\n--- Split and Join ---");
        String csv = "apple,banana,cherry,date";
        String[] fruits = csv.split(",");
        System.out.println("Split: " + Arrays.toString(fruits));
        
        String joined = String.join(" - ", fruits);
        System.out.println("Join: " + joined);
        
        // ----- 9.6 Converting to/from char array -----
        String word = "Java";
        char[] chars = word.toCharArray();
        System.out.println("Char array: " + Arrays.toString(chars));
        
        String fromChars = new String(chars);
        System.out.println("Back to String: " + fromChars);
        
        // ----- 9.7 Checking empty or blank -----
        System.out.println("\n--- isEmpty vs isBlank (Java 11+) ---");
        String empty = "";
        String blank = "   ";
        System.out.println("isEmpty on empty: " + empty.isEmpty());
        System.out.println("isEmpty on blank: " + blank.isEmpty());
        System.out.println("isBlank on blank: " + blank.isBlank());  // Java 11+
        
        // ----- 9.8 repeat() and indent() (Java 11+) -----
        System.out.println("\n--- repeat() (Java 11+) ---");
        String star = "*";
        System.out.println(star.repeat(10));
        
        
        System.out.println("\n========== Part 10: StringBuilder ==========\n");
        
        // ----- 10.1 Why StringBuilder? (performance) -----
        System.out.println("--- Performance comparison ---");
        
        // Inefficient way (creates many String objects)
        long start = System.nanoTime();
        String result = "";
        for (int i = 0; i < 10000; i++) {
            result += i;  // Creates new String each time (BAD)
        }
        long end = System.nanoTime();
        System.out.println("String concatenation: " + (end - start) / 1000000 + " ms");
        
        // Efficient way
        start = System.nanoTime();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10000; i++) {
            sb.append(i);  // Modifies same object (GOOD)
        }
        end = System.nanoTime();
        System.out.println("StringBuilder append: " + (end - start) / 1000000 + " ms");
        
        // ----- 10.2 StringBuilder methods -----
        System.out.println("\n--- StringBuilder Methods ---");
        StringBuilder sbuilder = new StringBuilder("Hello");
        System.out.println("Original: " + sbuilder);
        
        sbuilder.append(" World");
        System.out.println("append(): " + sbuilder);
        
        sbuilder.insert(5, " Beautiful");
        System.out.println("insert(): " + sbuilder);
        
        sbuilder.replace(6, 15, "Amazing");
        System.out.println("replace(): " + sbuilder);
        
        sbuilder.delete(6, 13);
        System.out.println("delete(): " + sbuilder);
        
        sbuilder.reverse();
        System.out.println("reverse(): " + sbuilder);
        
        sbuilder.reverse();
        System.out.println("reverse back: " + sbuilder);
        
        System.out.println("charAt(0): " + sbuilder.charAt(0));
        System.out.println("length(): " + sbuilder.length());
        System.out.println("capacity(): " + sbuilder.capacity());
        
        sbuilder.setCharAt(0, 'h');
        System.out.println("setCharAt(): " + sbuilder);
        
        String finalString = sbuilder.toString();
        System.out.println("toString(): " + finalString);
        
        // ----- 10.3 StringBuilder vs StringBuffer (thread safety) -----
        System.out.println("\n--- StringBuilder vs StringBuffer ---");
        System.out.println("StringBuilder: NOT thread-safe, but faster");
        System.out.println("StringBuffer: Thread-safe (synchronized), but slower");
        
        // StringBuffer example (same methods as StringBuilder)
        StringBuffer stringBuffer = new StringBuffer("Hello");
        stringBuffer.append(" World");
        System.out.println("StringBuffer: " + stringBuffer);
        
        
        System.out.println("\n========== Part 11: Practical Examples ==========\n");
        
        // ----- 11.1 Safe parsing with exception handling -----
        System.out.println("--- Safe Integer Parsing ---");
        System.out.println("parseIntSafe('123'): " + parseIntSafe("123"));
        System.out.println("parseIntSafe('abc'): " + parseIntSafe("abc"));
        System.out.println("parseIntSafe(null): " + parseIntSafe(null));
        
        // ----- 11.2 Building email from name -----
        System.out.println("\n--- Building email from name ---");
        String name = "Ali Rezaei";
        String email = buildEmail(name);
        System.out.println("Email for '" + name + "': " + email);
        
        // ----- 11.3 Palindrome check -----
        System.out.println("\n--- Palindrome check ---");
        System.out.println("Is 'racecar' palindrome? " + isPalindrome("racecar"));
        System.out.println("Is 'hello' palindrome? " + isPalindrome("hello"));
        
        // ----- 11.4 Count vowels in string -----
        System.out.println("\n--- Count vowels ---");
        System.out.println("Vowels in 'Hello World': " + countVowels("Hello World"));
        
        // ----- 11.5 Reverse words in sentence -----
        System.out.println("\n--- Reverse words ---");
        String sentence = "Hello Java World";
        System.out.println("Original: " + sentence);
        System.out.println("Reversed words: " + reverseWords(sentence));
        
        // ----- 11.6 Remove duplicates from string -----
        System.out.println("\n--- Remove duplicates ---");
        System.out.println("Remove duplicates from 'programming': " + removeDuplicates("programming"));
        
        // ----- 11.7 Exception handling in file reading with StringBuilder -----
        System.out.println("\n--- Read file content with StringBuilder ---");
        String content = readFileContent("test.txt");
        System.out.println("File content: " + (content != null ? content : "File not found"));
        
        System.out.println("\n✅ Exception_String file executed successfully!");
    }
    
    // ==================== Helper Methods ====================
    
    private static int testFinally() {
        try {
            return 1;
        } catch (Exception e) {
            return 2;
        } finally {
            System.out.println("Finally runs before return");
            // return 3;  // Would override try's return!
        }
        // return 4;  // Unreachable
    }
    
    private static void readFile(String filename) throws IOException {
        FileReader fr = new FileReader(filename);
        fr.read();
        fr.close();
    }
    
    private static void riskyMethod() throws IOException {
        throw new IOException("Something went wrong in riskyMethod");
    }
    
    private static void validateAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative: " + age);
        }
        if (age < 18) {
            throw new IllegalArgumentException("Age must be 18 or above. Got: " + age);
        }
        System.out.println("Valid age: " + age);
    }
    
    private static void withdrawMoney(double balance, double amount) throws Exception {
        if (amount > balance) {
            throw new Exception("Insufficient funds. Balance: " + balance + ", Requested: " + amount);
        }
        System.out.println("Withdrew: " + amount);
    }
    
    private static void processWithRethrow() throws Exception {
        try {
            int x = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Caught in processWithRethrow, rethrowing...");
            throw new Exception("Wrapped exception", e);
        }
    }
    
    private static void setTemperature(int temp) {
        if (temp < -50 || temp > 100) {
            throw new InvalidTemperatureException("Invalid temperature: " + temp);
        }
        System.out.println("Temperature set to: " + temp);
    }
    
    private static void registerUser(String username, String password) throws ValidationException {
        if (username == null || username.trim().isEmpty()) {
            throw new ValidationException("USERNAME_EMPTY", "Username cannot be empty");
        }
        if (password == null || password.length() < 6) {
            throw new ValidationException("WEAK_PASSWORD", "Password must be at least 6 characters");
        }
        System.out.println("User registered: " + username);
    }
    
    private static void outerMethod() throws BusinessException {
        try {
            innerMethod();
        } catch (Exception e) {
            throw new BusinessException("Business rule violation", e);
        }
    }
    
    private static void innerMethod() {
        throw new RuntimeException("Database connection failed");
    }
    
    private static void causeException() {
        causeAnotherException();
    }
    
    private static void causeAnotherException() {
        throw new RuntimeException("Original exception message");
    }
    
    // ----- Safe parsing methods -----
    private static int parseIntSafe(String str) {
        if (str == null) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            System.out.println("Warning: Could not parse '" + str + "' - using default 0");
            return 0;
        }
    }
    
    // ----- String manipulation methods -----
    private static String buildEmail(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            return "default@example.com";
        }
        
        StringBuilder email = new StringBuilder();
        String[] parts = fullName.trim().toLowerCase().split(" ");
        
        if (parts.length >= 1) {
            email.append(parts[0]);
        }
        if (parts.length >= 2) {
            email.append(".").append(parts[parts.length - 1]);
        }
        email.append("@company.com");
        
        return email.toString();
    }
    
    private static boolean isPalindrome(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        String clean = str.toLowerCase().replaceAll("[^a-z0-9]", "");
        StringBuilder reversed = new StringBuilder(clean).reverse();
        return clean.equals(reversed.toString());
    }
    
    private static int countVowels(String str) {
        if (str == null) return 0;
        int count = 0;
        String vowels = "aeiouAEIOU";
        for (char c : str.toCharArray()) {
            if (vowels.indexOf(c) != -1) {
                count++;
            }
        }
        return count;
    }
    
    private static String reverseWords(String sentence) {
        if (sentence == null) return null;
        String[] words = sentence.split(" ");
        StringBuilder result = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            result.append(words[i]);
            if (i > 0) result.append(" ");
        }
        return result.toString();
    }
    
    private static String removeDuplicates(String str) {
        if (str == null) return null;
        StringBuilder result = new StringBuilder();
        Set<Character> seen = new HashSet<>();
        for (char c : str.toCharArray()) {
            if (!seen.contains(c)) {
                seen.add(c);
                result.append(c);
            }
        }
        return result.toString();
    }
    
    private static String readFileContent(String filename) {
        StringBuilder content = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                content.append(line).append("\n");
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename);
            return null;
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return null;
        }
        return content.toString();
    }
}

// ==================== Custom Exceptions ====================

// Unchecked custom exception (extends RuntimeException)
class InvalidTemperatureException extends RuntimeException {
    public InvalidTemperatureException(String message) {
        super(message);
    }
}

// Checked custom exception (extends Exception)
class ValidationException extends Exception {
    private String errorCode;
    
    public ValidationException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }
    
    public String getErrorCode() {
        return errorCode;
    }
}

// Exception with cause chaining
class BusinessException extends Exception {
    public BusinessException(String message, Throwable cause) {
        super(message, cause);
    }
}

// ==================== AutoCloseable Resources for try-with-resources ====================

class DatabaseConnection implements AutoCloseable {
    public DatabaseConnection() {
        System.out.println("Database connection opened");
    }
    
    public void query(String sql) {
        System.out.println("Executing: " + sql);
    }
    
    @Override
    public void close() {
        System.out.println("Database connection closed");
    }
}

class ResourceOne implements AutoCloseable {
    public ResourceOne() {
        System.out.println("ResourceOne acquired");
    }
    
    public void use() {
        System.out.println("Using ResourceOne");
    }
    
    @Override
    public void close() {
        System.out.println("ResourceOne closed");
    }
}

class ResourceTwo implements AutoCloseable {
    public ResourceTwo() {
        System.out.println("ResourceTwo acquired");
    }
    
    public void use() {
        System.out.println("Using ResourceTwo");
    }
    
    @Override
    public void close() {
        System.out.println("ResourceTwo closed");
    }
}
