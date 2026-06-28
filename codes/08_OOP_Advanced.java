// ======================================================
// File: 08_OOP_Advanced.java
// Topics: Multiple Classes Interaction, Encapsulation, Static Members,
//         Exception Handling, Abstract Classes, Interfaces, Enum, Collections
// ======================================================

public class OOPAdvanced {
    
    public static void main(String[] args) {
        
        System.out.println("========== Part 1: Multiple Classes Interaction ==========\n");
        
        // ----- 1.1 Bank system with multiple interacting classes -----
        Bank bank = new Bank("Melli Bank");
        
        Customer customer1 = new Customer("Ali Rezaei", "123456789");
        Customer customer2 = new Customer("Sara Mohammadi", "987654321");
        
        bank.addCustomer(customer1);
        bank.addCustomer(customer2);
        
        // Create accounts
        Account account1 = new Account("ACC1001", 5000.0);
        Account account2 = new Account("ACC1002", 3000.0);
        Account account3 = new Account("ACC1003", 10000.0);
        
        customer1.addAccount(account1);
        customer1.addAccount(account2);
        customer2.addAccount(account3);
        
        // Perform transactions
        account1.deposit(1000);
        account1.withdraw(500);
        account2.transfer(account3, 2000);
        
        // Display bank info
        bank.displayAllCustomers();
        
        // ----- 1.2 Composition example (University system) -----
        System.out.println("\n--- University System (Composition) ---");
        
        Department csDept = new Department("Computer Science");
        csDept.addCourse(new Course("CS101", "Java Programming", 3));
        csDept.addCourse(new Course("CS102", "Data Structures", 3));
        csDept.addCourse(new Course("CS103", "Algorithms", 4));
        
        Professor prof = new Professor("Dr. Hashemi", "Computer Science");
        csDept.setProfessor(prof);
        
        Student uniStudent = new Student("Neda Ahmadi", "99123456");
        uniStudent.enrollCourse("CS101");
        uniStudent.enrollCourse("CS102");
        
        csDept.addStudent(uniStudent);
        csDept.displayInfo();
        
        
        System.out.println("\n========== Part 2: Encapsulation ==========\n");
        
        // ----- 2.1 Fully encapsulated class with validation -----
        Product product = new Product("Laptop", 1200.0, -5);  // negative quantity will be validated
        
        System.out.println("Product: " + product.getName());
        System.out.println("Price: $" + product.getPrice());
        System.out.println("Quantity: " + product.getQuantity());
        
        product.setPrice(1350.0);
        product.setQuantity(10);
        product.addStock(5);
        product.sellStock(3);
        
        System.out.println("After updates - Quantity: " + product.getQuantity());
        System.out.println("Total value: $" + product.calculateTotalValue());
        
        // Trying invalid operations
        product.sellStock(100);  // Will show error message
        
        
        System.out.println("\n========== Part 3: Static Members Deep Dive ==========\n");
        
        // ----- 3.1 Static variables and methods -----
        System.out.println("Company name (static): " + Employee.companyName);
        System.out.println("Total employees: " + Employee.getTotalEmployees());
        
        Employee emp1 = new Employee("Mohammad", 50000);
        Employee emp2 = new Employee("Zahra", 60000);
        Employee emp3 = new Employee("Reza", 55000);
        
        System.out.println("After creating 3 employees: " + Employee.getTotalEmployees());
        
        // ----- 3.2 Static block (runs once when class loads) -----
        System.out.println("\n--- Static block demo ---");
        System.out.println("Static config: " + DatabaseConfig.getConfig());
        
        // ----- 3.3 Static nested class -----
        System.out.println("\n--- Static nested class ---");
        OuterClass.StaticNested nested = new OuterClass.StaticNested();
        nested.display();
        
        // ----- 3.4 Non-static inner class (requires outer instance) -----
        OuterClass outer = new OuterClass();
        OuterClass.InnerClass inner = outer.new InnerClass();
        inner.display();
        
        
        System.out.println("\n========== Part 4: Exception Handling ==========\n");
        
        // ----- 4.1 Try-catch-finally -----
        try {
            int[] numbers = {1, 2, 3};
            System.out.println("Accessing index 5: " + numbers[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught: " + e.getMessage());
        } finally {
            System.out.println("Finally block always executes");
        }
        
        // ----- 4.2 Multiple catch blocks -----
        try {
            String str = null;
            System.out.println(str.length());
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("General exception: " + e.getMessage());
        }
        
        // ----- 4.3 Try with multiple exceptions in one catch (Java 7+) -----
        try {
            int result = 10 / 0;
        } catch (ArithmeticException | NullPointerException e) {
            System.out.println("Caught arithmetic or null exception");
        }
        
        // ----- 4.4 Throwing custom exception -----
        BankAccount account = new BankAccount(1000);
        try {
            account.withdraw(1500);
        } catch (InsufficientFundsException e) {
            System.out.println("Custom exception: " + e.getMessage());
            System.out.println("Shortage: $" + e.getShortage());
        }
        
        // ----- 4.5 Try-catch with resources (try-with-resources) -----
        System.out.println("\n--- Try-with-resources ---");
        try (ResourceDemo resource = new ResourceDemo()) {
            resource.doSomething();
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
        
        // ----- 4.6 throw vs throws -----
        Validator validator = new Validator();
        try {
            validator.validateAge(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Validation failed: " + e.getMessage());
        }
        
        
        System.out.println("\n========== Part 5: Abstract Classes ==========\n");
        
        // Cannot instantiate abstract class
        // Vehicle v = new Vehicle();  // ERROR!
        
        Car car = new Car("Toyota Camry", 4);
        Motorcycle bike = new Motorcycle("Honda CBR", true);
        
        car.start();
        car.displayInfo();
        car.honk();
        
        bike.start();
        bike.displayInfo();
        
        // Polymorphism with abstract class
        System.out.println("\n--- Polymorphism with abstract class ---");
        Vehicle[] vehicles = {car, bike};
        for (Vehicle v : vehicles) {
            v.start();
            v.displayInfo();
        }
        
        
        System.out.println("\n========== Part 6: Interfaces ==========\n");
        
        // ----- 6.1 Basic interface implementation -----
        SmartPhone iphone = new SmartPhone("iPhone 15");
        SmartPhone samsung = new SmartPhone("Galaxy S24");
        
        iphone.powerOn();
        iphone.call("09121234567");
        iphone.sendSMS("09121234567", "Hello!");
        iphone.browseWeb("www.google.com");
        iphone.powerOff();
        
        // ----- 6.2 Multiple interface implementation -----
        FlyingCar flyingCar = new FlyingCar("AeroMobile");
        flyingCar.drive();
        flyingCar.fly();
        flyingCar.park();
        
        // ----- 6.3 Interface polymorphism -----
        System.out.println("\n--- Interface polymorphism ---");
        Drawable[] drawables = {
            new Circle(5.0),
            new Rectangle(4.0, 6.0),
            new Square(3.0)
        };
        
        for (Drawable d : drawables) {
            d.draw();
            System.out.println("Area: " + d.getArea());
        }
        
        // ----- 6.4 Default and static methods in interface (Java 8+) -----
        System.out.println("\n--- Default and static methods ---");
        Logger logger = new ConsoleLogger();
        logger.log("This is a message");
        logger.logWithTimestamp("Important message");
        Logger.info();  // Static interface method
        
        
        System.out.println("\n========== Part 7: Enum ==========\n");
        
        // ----- 7.1 Basic enum usage -----
        Day today = Day.MONDAY;
        System.out.println("Today: " + today);
        
        // Switch with enum
        switch (today) {
            case SATURDAY:
            case FRIDAY:
                System.out.println("Weekend!");
                break;
            default:
                System.out.println("Weekday");
                break;
        }
        
        // ----- 7.2 Enum with fields and methods -----
        for (PriorityLevel level : PriorityLevel.values()) {
            System.out.println(level + " - Code: " + level.getCode() + 
                               ", Description: " + level.getDescription());
        }
        
        // Get enum from value
        PriorityLevel high = PriorityLevel.fromCode(3);
        System.out.println("\nPriority from code 3: " + high);
        
        // ----- 7.3 Enum with custom behavior -----
        Operation add = Operation.ADD;
        System.out.println("5 + 3 = " + add.apply(5, 3));
        System.out.println("10 - 4 = " + Operation.SUBTRACT.apply(10, 4));
        System.out.println("6 * 7 = " + Operation.MULTIPLY.apply(6, 7));
        System.out.println("15 / 3 = " + Operation.DIVIDE.apply(15, 3));
        
        
        System.out.println("\n========== Part 8: Collections Framework ==========\n");
        
        // ----- 8.1 ArrayList (dynamic array) -----
        java.util.ArrayList<String> names = new java.util.ArrayList<>();
        names.add("Ali");
        names.add("Reza");
        names.add("Sara");
        names.add("Neda");
        names.add("Ali");  // Allows duplicates
        
        System.out.println("ArrayList: " + names);
        System.out.println("Get index 2: " + names.get(2));
        System.out.println("Remove 'Reza': " + names.remove("Reza"));
        System.out.println("After removal: " + names);
        
        // Iteration
        System.out.print("Iterating: ");
        for (String name : names) {
            System.out.print(name + " ");
        }
        System.out.println();
        
        // ----- 8.2 HashSet (no duplicates, no order) -----
        java.util.HashSet<Integer> numbersSet = new java.util.HashSet<>();
        numbersSet.add(10);
        numbersSet.add(20);
        numbersSet.add(30);
        numbersSet.add(10);  // Duplicate - will be ignored
        System.out.println("\nHashSet: " + numbersSet);
        System.out.println("Contains 20? " + numbersSet.contains(20));
        
        // ----- 8.3 HashMap (key-value pairs) -----
        java.util.HashMap<String, Integer> scores = new java.util.HashMap<>();
        scores.put("Ali", 85);
        scores.put("Sara", 92);
        scores.put("Reza", 78);
        
        System.out.println("\nHashMap: " + scores);
        System.out.println("Ali's score: " + scores.get("Ali"));
        
        // Iterate through map
        for (java.util.Map.Entry<String, Integer> entry : scores.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        
        // ----- 8.4 LinkedList (implements List and Deque) -----
        java.util.LinkedList<String> queue = new java.util.LinkedList<>();
        queue.add("First");
        queue.add("Second");
        queue.add("Third");
        System.out.println("\nLinkedList as queue: " + queue);
        System.out.println("Remove first: " + queue.removeFirst());
        System.out.println("After removal: " + queue);
        
        System.out.println("\n✅ OOP Advanced file executed successfully!");
    }
}

// ==================== Part 1: Multiple Classes Interaction ====================

class Bank {
    private String name;
    private java.util.ArrayList<Customer> customers;
    
    public Bank(String name) {
        this.name = name;
        this.customers = new java.util.ArrayList<>();
    }
    
    public void addCustomer(Customer customer) {
        customers.add(customer);
        System.out.println("Customer " + customer.getName() + " added to " + name);
    }
    
    public void displayAllCustomers() {
        System.out.println("\nBank: " + name);
        for (Customer c : customers) {
            c.displayInfo();
        }
    }
}

class Customer {
    private String name;
    private String nationalId;
    private java.util.ArrayList<Account> accounts;
    
    public Customer(String name, String nationalId) {
        this.name = name;
        this.nationalId = nationalId;
        this.accounts = new java.util.ArrayList<>();
    }
    
    public String getName() { return name; }
    
    public void addAccount(Account account) {
        accounts.add(account);
        System.out.println("Account " + account.getAccountNumber() + " added for " + name);
    }
    
    public void displayInfo() {
        System.out.println("  Customer: " + name + " (ID: " + nationalId + ")");
        for (Account acc : accounts) {
            System.out.println("    Account: " + acc.getAccountNumber() + 
                               ", Balance: $" + acc.getBalance());
        }
    }
}

class Account {
    private String accountNumber;
    private double balance;
    
    public Account(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }
    
    public String getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }
    
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited $" + amount + " to " + accountNumber);
        }
    }
    
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew $" + amount + " from " + accountNumber);
            return true;
        }
        System.out.println("Withdrawal failed: insufficient balance");
        return false;
    }
    
    public boolean transfer(Account target, double amount) {
        if (withdraw(amount)) {
            target.deposit(amount);
            System.out.println("Transferred $" + amount + " from " + accountNumber + 
                               " to " + target.accountNumber);
            return true;
        }
        return false;
    }
}

// University system classes
class Department {
    private String name;
    private Professor professor;
    private java.util.ArrayList<Course> courses;
    private java.util.ArrayList<Student> students;
    
    public Department(String name) {
        this.name = name;
        this.courses = new java.util.ArrayList<>();
        this.students = new java.util.ArrayList<>();
    }
    
    public void setProfessor(Professor p) { this.professor = p; }
    public void addCourse(Course c) { courses.add(c); }
    public void addStudent(Student s) { students.add(s); }
    
    public void displayInfo() {
        System.out.println("Department: " + name);
        if (professor != null) professor.display();
        System.out.println("Courses:");
        for (Course c : courses) c.display();
        System.out.println("Students:");
        for (Student s : students) s.display();
    }
}

class Professor {
    private String name;
    private String department;
    
    public Professor(String name, String department) {
        this.name = name;
        this.department = department;
    }
    
    public void display() { System.out.println("  Professor: " + name + " (" + department + ")"); }
}

class Course {
    private String code;
    private String title;
    private int credits;
    
    public Course(String code, String title, int credits) {
        this.code = code;
        this.title = title;
        this.credits = credits;
    }
    
    public void display() { System.out.println("    " + code + ": " + title + " (" + credits + " credits)"); }
}

// ==================== Part 2: Encapsulation ====================

class Product {
    private String name;
    private double price;
    private int quantity;
    
    public Product(String name, double price, int quantity) {
        this.name = name;
        setPrice(price);
        setQuantity(quantity);
    }
    
    public String getName() { return name; }
    
    public double getPrice() { return price; }
    
    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Error: Price cannot be negative");
            this.price = 0;
        }
    }
    
    public int getQuantity() { return quantity; }
    
    public void setQuantity(int quantity) {
        if (quantity >= 0) {
            this.quantity = quantity;
        } else {
            System.out.println("Error: Quantity cannot be negative. Setting to 0");
            this.quantity = 0;
        }
    }
    
    public void addStock(int amount) {
        if (amount > 0) {
            quantity += amount;
            System.out.println("Added " + amount + " units. New quantity: " + quantity);
        }
    }
    
    public void sellStock(int amount) {
        if (amount > 0 && amount <= quantity) {
            quantity -= amount;
            System.out.println("Sold " + amount + " units. Remaining: " + quantity);
        } else {
            System.out.println("Error: Cannot sell " + amount + " units. Available: " + quantity);
        }
    }
    
    public double calculateTotalValue() {
        return price * quantity;
    }
}

// ==================== Part 3: Static Members ====================

class Employee {
    private static int totalEmployees = 0;
    private static final String companyName = "JavaTech Corp";
    
    private String name;
    private double salary;
    private int employeeId;
    
    static {
        System.out.println("Employee class loaded. Initializing static block.");
    }
    
    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
        this.employeeId = ++totalEmployees;
        System.out.println("Created employee: " + name + " (ID: " + employeeId + ")");
    }
    
    public static int getTotalEmployees() { return totalEmployees; }
    public static String getCompanyName() { return companyName; }
}

class DatabaseConfig {
    private static String config;
    
    static {
        System.out.println("Loading database configuration...");
        config = "jdbc:mysql://localhost:3306/mydb";
        // Simulate loading from file
    }
    
    public static String getConfig() { return config; }
}

class OuterClass {
    private String outerField = "Outer field";
    private static String staticOuterField = "Static outer field";
    
    // Static nested class
    static class StaticNested {
        void display() {
            System.out.println("Static nested class");
            System.out.println("Can only access static outer members: " + staticOuterField);
        }
    }
    
    // Non-static inner class
    class InnerClass {
        void display() {
            System.out.println("Non-static inner class");
            System.out.println("Can access all outer members: " + outerField);
            System.out.println("Also static: " + staticOuterField);
        }
    }
}

// ==================== Part 4: Exception Handling ====================

class InsufficientFundsException extends Exception {
    private double shortage;
    
    public InsufficientFundsException(String message, double shortage) {
        super(message);
        this.shortage = shortage;
    }
    
    public double getShortage() { return shortage; }
}

class BankAccount {
    private double balance;
    
    public BankAccount(double balance) {
        this.balance = balance;
    }
    
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds", amount - balance);
        }
        balance -= amount;
        System.out.println("Withdrew $" + amount + ". Remaining: $" + balance);
    }
}

class ResourceDemo implements AutoCloseable {
    public ResourceDemo() {
        System.out.println("Resource acquired");
    }
    
    public void doSomething() {
        System.out.println("Doing something with resource");
    }
    
    @Override
    public void close() {
        System.out.println("Resource closed automatically");
    }
}

class Validator {
    public void validateAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative: " + age);
        }
        if (age < 18) {
            throw new IllegalArgumentException("Age must be 18 or above");
        }
        System.out.println("Valid age: " + age);
    }
}

// ==================== Part 5: Abstract Classes ====================

abstract class Vehicle {
    protected String model;
    
    public Vehicle(String model) {
        this.model = model;
    }
    
    public abstract void start();
    public abstract void displayInfo();
    
    public void stop() {
        System.out.println(model + " is stopping");
    }
}

class Car extends Vehicle {
    private int doors;
    
    public Car(String model, int doors) {
        super(model);
        this.doors = doors;
    }
    
    @Override
    public void start() {
        System.out.println(model + " car is starting with ignition key");
    }
    
    @Override
    public void displayInfo() {
        System.out.println("Car: " + model + ", Doors: " + doors);
    }
    
    public void honk() {
        System.out.println(model + " honks: Beep beep!");
    }
}

class Motorcycle extends Vehicle {
    private boolean hasFairing;
    
    public Motorcycle(String model, boolean hasFairing) {
        super(model);
        this.hasFairing = hasFairing;
    }
    
    @Override
    public void start() {
        System.out.println(model + " motorcycle is starting with button");
    }
    
    @Override
    public void displayInfo() {
        System.out.println("Motorcycle: " + model + ", Fairing: " + (hasFairing ? "Yes" : "No"));
    }
}

// ==================== Part 6: Interfaces ====================

interface Phone {
    void powerOn();
    void powerOff();
    void call(String number);
    void sendSMS(String number, String message);
}

interface WebBrowser {
    void browseWeb(String url);
}

class SmartPhone implements Phone, WebBrowser {
    private String model;
    private boolean isOn;
    
    public SmartPhone(String model) {
        this.model = model;
        this.isOn = false;
    }
    
    @Override
    public void powerOn() {
        isOn = true;
        System.out.println(model + " powered on");
    }
    
    @Override
    public void powerOff() {
        isOn = false;
        System.out.println(model + " powered off");
    }
    
    @Override
    public void call(String number) {
        if (isOn) System.out.println("Calling " + number + "...");
        else System.out.println("Phone is off");
    }
    
    @Override
    public void sendSMS(String number, String message) {
        if (isOn) System.out.println("SMS to " + number + ": " + message);
        else System.out.println("Phone is off");
    }
    
    @Override
    public void browseWeb(String url) {
        if (isOn) System.out.println("Browsing: " + url);
        else System.out.println("Phone is off");
    }
}

interface Drivable {
    void drive();
}

interface Flyable {
    void fly();
}

class FlyingCar implements Drivable, Flyable {
    private String model;
    
    public FlyingCar(String model) {
        this.model = model;
    }
    
    @Override
    public void drive() {
        System.out.println(model + " is driving on road");
    }
    
    @Override
    public void fly() {
        System.out.println(model + " is flying in air");
    }
    
    public void park() {
        System.out.println(model + " is parked");
    }
}

interface Drawable {
    void draw();
    double getArea();
}

abstract class Shape implements Drawable {
    protected String color;
    
    public Shape() {
        this.color = "Red";
    }
}

class Circle extends Shape {
    private double radius;
    
    public Circle(double radius) {
        this.radius = radius;
    }
    
    @Override
    public void draw() {
        System.out.println("Drawing a circle");
    }
    
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    private double width, height;
    
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    
    @Override
    public void draw() {
        System.out.println("Drawing a rectangle");
    }
    
    @Override
    public double getArea() {
        return width * height;
    }
}

class Square extends Shape {
    private double side;
    
    public Square(double side) {
        this.side = side;
    }
    
    @Override
    public void draw() {
        System.out.println("Drawing a square");
    }
    
    @Override
    public double getArea() {
        return side * side;
    }
}

interface Logger {
    void log(String message);
    
    default void logWithTimestamp(String message) {
        System.out.println(java.time.LocalDateTime.now() + " - " + message);
    }
    
    static void info() {
        System.out.println("Logger interface - static method");
    }
}

class ConsoleLogger implements Logger {
    @Override
    public void log(String message) {
        System.out.println("[LOG] " + message);
    }
}

// ==================== Part 7: Enum ====================

enum Day {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
}

enum PriorityLevel {
    LOW(1, "Low priority"),
    MEDIUM(2, "Medium priority"),
    HIGH(3, "High priority"),
    URGENT(4, "Urgent priority");
    
    private int code;
    private String description;
    
    PriorityLevel(int code, String description) {
        this.code = code;
        this.description = description;
    }
    
    public int getCode() { return code; }
    public String getDescription() { return description; }
    
    public static PriorityLevel fromCode(int code) {
        for (PriorityLevel level : values()) {
            if (level.code == code) return level;
        }
        return LOW;
    }
}

enum Operation {
    ADD {
        @Override
        public int apply(int a, int b) { return a + b; }
    },
    SUBTRACT {
        @Override
        public int apply(int a, int b) { return a - b; }
    },
    MULTIPLY {
        @Override
        public int apply(int a, int b) { return a * b; }
    },
    DIVIDE {
        @Override
        public int apply(int a, int b) { return a / b; }
    };
    
    public abstract int apply(int a, int b);
}
