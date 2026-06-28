// ======================================================
// File: 02_ControlFlow.java
// Topics: if-else, switch-case, Arrays, Matrices, Loops (for, while, do-while), break, continue
// ======================================================

public class ControlFlow {
    
    public static void main(String[] args) {
        
        // ==================== Part 1: if-else Statements ====================
        
        System.out.println("========== Part 1: if-else Statements ==========\n");
        
        int score = 85;
        
        // ----- 1.1 Simple if -----
        if (score >= 60) {
            System.out.println("Passed");
        }
        
        // ----- 1.2 if-else -----
        int age = 16;
        if (age >= 18) {
            System.out.println("Adult");
        } else {
            System.out.println("Minor");
        }
        
        // ----- 1.3 if-else if-else (multiple conditions) -----
        if (score >= 90) {
            System.out.println("Grade: A");
        } else if (score >= 80) {
            System.out.println("Grade: B");
        } else if (score >= 70) {
            System.out.println("Grade: C");
        } else if (score >= 60) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F");
        }
        
        // ----- 1.4 Nested if -----
        int x = 10, y = 20;
        if (x > 0) {
            if (y > 0) {
                System.out.println("Both x and y are positive");
            }
        }
        
        // ----- 1.5 if with logical operators -----
        int year = 2024;
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println(year + " is a leap year");
        }

        // ----- 1.6 Ternary Operator (short if-else) -----
        int age2 = 20;
        String status = (age2 >= 18) ? "Adult" : "Minor";
        System.out.println("Ternary result: " + status);
        
        
        // ==================== Part 2: switch-case Statement ====================
        
        System.out.println("\n========== Part 2: switch-case ==========\n");
        
        // ----- 2.1 Basic switch (old style) -----
        int dayNumber = 3;
        String dayName;
        
        switch (dayNumber) {
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            case 3:
                dayName = "Wednesday";
                break;
            case 4:
                dayName = "Thursday";
                break;
            case 5:
                dayName = "Friday";
                break;
            case 6:
                dayName = "Saturday";
                break;
            case 7:
                dayName = "Sunday";
                break;
            default:
                dayName = "Invalid day";
                break;
        }
        System.out.println("Day: " + dayName);
        
        // ----- 2.2 switch with multiple cases (same action) -----
        char vowelCheck = 'a';
        switch (vowelCheck) {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println(vowelCheck + " is a vowel");
                break;
            default:
                System.out.println(vowelCheck + " is a consonant");
                break;
        }
        
        // ----- 2.3 switch with arrow syntax (Java 14+) - no fallthrough -----
        String month = "MAR";
        String season = switch (month) {
            case "DEC", "JAN", "FEB" -> "Winter";
            case "MAR", "APR", "MAY" -> "Spring";
            case "JUN", "JUL", "AUG" -> "Summer";
            case "SEP", "OCT", "NOV" -> "Fall";
            default -> "Unknown";
        };
        System.out.println("Season: " + season);
        
        // ----- 2.4 switch with yield (Java 14+) - for complex logic -----
        int num = 2;
        String result = switch (num) {
            case 1 -> {
                yield "One";
            }
            case 2 -> {
                yield "Two";
            }
            default -> {
                yield "Other";
            }
        };
        System.out.println("Switch with yield: " + result);
        
        
        // ==================== Part 3: Arrays ====================
        
        System.out.println("\n========== Part 3: Arrays ==========\n");
        
        // ----- 3.1 Declaring and initializing arrays -----
        
        // Method 1: Declaration then initialization
        int[] numbers1 = new int[5];
        numbers1[0] = 10;
        numbers1[1] = 20;
        numbers1[2] = 30;
        numbers1[3] = 40;
        numbers1[4] = 50;
        
        // Method 2: Declaration with values
        int[] numbers2 = {1, 2, 3, 4, 5};
        
        // Method 3: Using new keyword with values
        int[] numbers3 = new int[]{6, 7, 8, 9, 10};
        
        // ----- 3.2 Accessing array elements -----
        System.out.println("First element: " + numbers2[0]);
        System.out.println("Third element: " + numbers2[2]);
        System.out.println("Array length: " + numbers2.length);
        
        // ----- 3.3 Iterating through arrays -----
        System.out.print("Array elements: ");
        for (int j = 0; j < numbers2.length; j++) {
            System.out.print(numbers2[j] + " ");
        }
        System.out.println();
        
        // ----- 3.4 Enhanced for loop (for-each) -----
        System.out.print("For-each loop: ");
        for (int numValue : numbers2) {
            System.out.print(numValue + " ");
        }
        System.out.println();
        
        // ----- 3.5 Array of Strings -----
        String[] names = {"Ali", "Reza", "Sara", "Neda"};
        System.out.println("Names: " + names[0] + ", " + names[1] + ", " + names[2]);
        
        
        // ==================== Part 4: Matrices (2D Arrays) ====================
        
        System.out.println("\n========== Part 4: Matrices (2D Arrays) ==========\n");
        
        // ----- 4.1 Declaring and initializing 2D arrays -----
        
        // Method 1
        int[][] matrix1 = new int[3][3];
        matrix1[0][0] = 1;
        matrix1[0][1] = 2;
        matrix1[0][2] = 3;
        matrix1[1][0] = 4;
        matrix1[1][1] = 5;
        matrix1[1][2] = 6;
        matrix1[2][0] = 7;
        matrix1[2][1] = 8;
        matrix1[2][2] = 9;
        
        // Method 2: Direct initialization
        int[][] matrix2 = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        
        // ----- 4.2 Accessing 2D array elements -----
        System.out.println("Element at [1][1]: " + matrix2[1][1]);
        
        // ----- 4.3 Iterating through 2D arrays (nested loops) -----
        System.out.println("Matrix:");
        for (int row = 0; row < matrix2.length; row++) {
            for (int col = 0; col < matrix2[row].length; col++) {
                System.out.print(matrix2[row][col] + " ");
            }
            System.out.println();
        }
        
        // ----- 4.4 Jagged array (rows with different lengths) -----
        int[][] jagged = new int[3][];
        jagged[0] = new int[]{1, 2};
        jagged[1] = new int[]{3, 4, 5};
        jagged[2] = new int[]{6, 7, 8, 9};
        
        System.out.println("\nJagged array:");
        for (int row = 0; row < jagged.length; row++) {
            for (int col = 0; col < jagged[row].length; col++) {
                System.out.print(jagged[row][col] + " ");
            }
            System.out.println();
        }
        
        
        // ==================== Part 5: for Loop ====================
        
        System.out.println("\n========== Part 5: for Loop ==========\n");
        
        // ----- 5.1 Basic for loop -----
        System.out.print("Count 1 to 5: ");
        for (int counter = 1; counter <= 5; counter++) {
            System.out.print(counter + " ");
        }
        System.out.println();
        
        // ----- 5.2 for loop descending -----
        System.out.print("Count 5 to 1: ");
        for (int counter = 5; counter >= 1; counter--) {
            System.out.print(counter + " ");
        }
        System.out.println();
        
        // ----- 5.3 for loop with step -----
        System.out.print("Even numbers 2 to 10: ");
        for (int counter = 2; counter <= 10; counter += 2) {
            System.out.print(counter + " ");
        }
        System.out.println();
        
        // ----- 5.4 Sum of array elements using for loop -----
        int[] values = {10, 20, 30, 40, 50};
        int sum = 0;
        for (int k = 0; k < values.length; k++) {
            sum += values[k];
        }
        System.out.println("Sum of array: " + sum);
        
        // ----- 5.5 Find maximum in array -----
        int[] scores = {45, 78, 92, 63, 88, 79};
        int max = scores[0];
        for (int k = 1; k < scores.length; k++) {
            if (scores[k] > max) {
                max = scores[k];
            }
        }
        System.out.println("Maximum score: " + max);
        
        // ----- 5.6 Nested for loop (multiplication table) -----
        System.out.println("\nMultiplication table (5x5):");
        for (int row = 1; row <= 5; row++) {
            for (int col = 1; col <= 5; col++) {
                System.out.printf("%4d", row * col);
            }
            System.out.println();
        }
        
        
        // ==================== Part 6: while Loop ====================
        
        System.out.println("\n========== Part 6: while Loop ==========\n");
        
        // ----- 6.1 Basic while loop -----
        int count = 1;
        System.out.print("Count 1 to 5 with while: ");
        while (count <= 5) {
            System.out.print(count + " ");
            count++;
        }
        System.out.println();
        
        // ----- 6.2 while loop for user input simulation -----
        int attempts = 0;
        int maxAttempts = 3;
        boolean success = false;
        
        while (attempts < maxAttempts && !success) {
            System.out.println("Attempt " + (attempts + 1));
            // Simulating condition
            if (attempts == 2) {
                success = true;
                System.out.println("Success!");
            }
            attempts++;
        }
        
        // ----- 6.3 Sum of digits using while -----
        int number = 12345;
        int digitSum = 0;
        int temp = number;
        while (temp > 0) {
            digitSum += temp % 10;
            temp /= 10;
        }
        System.out.println("Sum of digits of " + number + " is: " + digitSum);
        
        // ----- 6.4 Reverse a number using while -----
        int numToReverse = 12345;
        int reversed = 0;
        int temp2 = numToReverse;
        while (temp2 > 0) {
            reversed = reversed * 10 + (temp2 % 10);
            temp2 /= 10;
        }
        System.out.println("Reverse of " + numToReverse + " is: " + reversed);
        
        
        // ==================== Part 7: do-while Loop ====================
        
        System.out.println("\n========== Part 7: do-while Loop ==========\n");
        
        // ----- 7.1 Basic do-while (executes at least once) -----
        int counter = 10;
        System.out.print("do-while (counter starts at 10): ");
        do {
            System.out.print(counter + " ");
            counter++;
        } while (counter <= 5);
        System.out.println(" - Loop executed once even though condition is false");
        
        // ----- 7.2 Menu example (simulated) -----
        int choice = 0;
        do {
            System.out.println("\nMenu:");
            System.out.println("1. Start");
            System.out.println("2. Settings");
            System.out.println("3. Exit");
            choice = 2;  // Simulating user input
            System.out.println("Selected: " + choice);
        } while (choice != 3);
        System.out.println("Exited menu");
        
        
        // ==================== Part 8: break and continue ====================
        
        System.out.println("\n========== Part 8: break and continue ==========\n");
        
        // ----- 8.1 break - exits the loop completely -----
        System.out.print("break when i == 3: ");
        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                break;
            }
            System.out.print(i + " ");
        }
        System.out.println(" (loop stopped at 3)");
        
        // ----- 8.2 continue - skips current iteration -----
        System.out.print("continue when i == 3: ");
        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                continue;
            }
            System.out.print(i + " ");
        }
        System.out.println(" (3 skipped)");
        
        // ----- 8.3 break in nested loops (breaks only inner loop) -----
        System.out.println("\nbreak in nested loops:");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i == 2 && j == 2) {
                    break;
                }
                System.out.print("(" + i + "," + j + ") ");
            }
            System.out.println();
        }
        
        // ----- 8.4 Using labeled break (breaks outer loop) -----
        System.out.println("\nLabeled break:");
        outerLoop:
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i == 2 && j == 2) {
                    break outerLoop;
                }
                System.out.print("(" + i + "," + j + ") ");
            }
            System.out.println();
        }
        System.out.println("\nOuter loop also stopped");
        
        // ----- 8.5 continue in while loop -----
        System.out.print("\ncontinue in while (print odd numbers 1-10): ");
        int n = 0;
        while (n < 10) {
            n++;
            if (n % 2 == 0) {
                continue;
            }
            System.out.print(n + " ");
        }
        System.out.println();
        
        // ----- 8.6 Infinite loop with break (proper way to exit) -----
        System.out.print("Loop with break condition: ");
        int loopCounter = 0;
        while (true) {
            loopCounter++;
            System.out.print(loopCounter + " ");
            if (loopCounter >= 5) {
                break;
            }
        }
        System.out.println(" (stopped)");
        
        System.out.println("\n✅ ControlFlow file executed successfully!");
    }
}
