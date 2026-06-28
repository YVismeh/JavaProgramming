// ======================================================
// File: 01_Basics.java
// Topics: Variables, Operators, Constants, Data Types, Type Conversion, String
// ======================================================

public class Basics {
    
    // ==================== Part 1: Variables & Data Types ====================
    
    public static void main(String[] args) {
        
        // ----- 1.1 Primitive Types -----
        byte b = 100;              // 8-bit, -128 to 127
        short s = 30000;           // 16-bit
        int i = 1000000;           // 32-bit (most common)
        long l = 10000000000L;     // 64-bit, need L suffix
        
        float f = 3.14f;           // 32-bit, need f suffix
        double d = 3.1415926535;   // 64-bit (higher precision)
        
        char c = 'A';              // 16-bit, single quotes
        boolean bool = true;       // true or false only
        
        // ----- 1.2 Non-Primitive Types -----
        String text = "Hello Java";
        int[] array = new int[5];
        
        // ----- 1.3 Print values -----
        System.out.println("byte: " + b);
        System.out.println("double: " + d);
        System.out.println("char: " + c);
        System.out.println("String: " + text);
        
        
        // ==================== Part 2: Type Conversion ====================
        
        // ----- 2.1 Implicit Conversion (Widening) - automatic, safe -----
        int numInt = 100;
        long numLong = numInt;      // int -> long (automatic)
        double numDouble = numInt;  // int -> double (automatic)
        System.out.println("\nImplicit conversion: " + numDouble);
        
        // ----- 2.2 Explicit Conversion (Narrowing) - manual, may lose data -----
        double pi = 3.14159;
        int intPi = (int) pi;       // (type) value -> result: 3
        System.out.println("Explicit double to int: " + intPi);
        
        long bigNum = 10000000000L;
        int smallNum = (int) bigNum; // Risk of overflow
        System.out.println("Explicit long to int (overflow possible): " + smallNum);
        
        // ----- 2.3 String to Number -----
        String numberStr = "123";
        int parsedInt = Integer.parseInt(numberStr);
        double parsedDouble = Double.parseDouble("3.14");
        System.out.println("Parse String to int: " + parsedInt);
        
        // ----- 2.4 Number to String -----
        String fromInt = String.valueOf(456);
        String fromInt2 = 456 + "";
        System.out.println("Number to String: " + fromInt);
        
        
        // ==================== Part 3: Operators ====================
        
        int a = 10, x = 5;
        
        // ----- 3.1 Arithmetic Operators -----
        System.out.println("\n--- Arithmetic Operators ---");
        System.out.println("Addition: " + (a + x));
        System.out.println("Subtraction: " + (a - x));
        System.out.println("Multiplication: " + (a * x));
        System.out.println("Division: " + (a / x));
        System.out.println("Modulus: " + (a % x));
        
        // Integer division truncates decimal
        System.out.println("10 / 3 = " + (10 / 3));     // 3
        System.out.println("10 / 3.0 = " + (10 / 3.0)); // 3.333
        
        // ----- 3.2 Assignment Operators -----
        int y = 5;
        y += 3;   // y = y + 3
        y -= 2;   // y = y - 2
        y *= 4;   // y = y * 4
        y /= 2;   // y = y / 2
        y %= 3;   // y = y % 3
        System.out.println("After assignment operators: " + y);
        
        // ----- 3.3 Increment/Decrement Operators -----
        int counter = 5;
        System.out.println("counter++: " + (counter++)); // prints 5, then increments
        System.out.println("counter now: " + counter);   // 6
        System.out.println("++counter: " + (++counter)); // increments to 7, then prints
        
        // ----- 3.4 Comparison Operators (result is boolean) -----
        System.out.println("\n--- Comparison Operators ---");
        System.out.println("10 == 10: " + (10 == 10));
        System.out.println("10 != 5: " + (10 != 5));
        System.out.println("10 > 5: " + (10 > 5));
        System.out.println("10 < 5: " + (10 < 5));
        System.out.println("10 >= 10: " + (10 >= 10));
        System.out.println("10 <= 9: " + (10 <= 9));
        
        // ----- 3.5 Logical Operators -----
        boolean p = true, q = false;
        System.out.println("\n--- Logical Operators ---");
        System.out.println("p && q: " + (p && q));  // AND
        System.out.println("p || q: " + (p || q));  // OR
        System.out.println("!p: " + (!p));          // NOT
        
        // ----- 3.6 Ternary Operator (short if-else) -----
        int age = 20;
        String status = (age >= 18) ? "Adult" : "Minor";
        System.out.println("Ternary result: " + status);
        
        
        // ==================== Part 4: Constants (final) ====================
        
        final double PI = 3.14159;
        final String COMPANY_NAME = "JavaLearn";
        
        // PI = 3.14;   // ERROR! Cannot reassign a final variable
        
        System.out.println("\nConstant PI: " + PI);
        System.out.println("Constant COMPANY_NAME: " + COMPANY_NAME);
        
        // Naming convention for constants: UPPER_SNAKE_CASE
        
        
        // ==================== Part 5: Clean Code Naming ====================
        
        // Good naming examples:
        String validUserName = "ali";
        int maxStudentCount = 100;
        double calculateTotalPrice = 0.0;
        
        // Bad naming (commented out):
        // String u = "ali";
        // int m = 100;
        
        System.out.println("\n✅ Basics file executed successfully!");
    }
}
