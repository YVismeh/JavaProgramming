// ======================================================
// File: 07_OOP_Basics.java
// Topics: Class, Object, Constructor, Inheritance, Polymorphism, Overloading, Overriding, super, this
// ======================================================

public class OOPBasics {
    
    public static void main(String[] args) {
        
        System.out.println("========== Part 1: Class and Object ==========\n");
        
        // ----- 1.1 Creating objects using different constructors -----
        
        // Using default constructor
        Student student1 = new Student();
        student1.displayInfo();
        
        // Using parameterized constructor
        Student student2 = new Student("Ali Rezaei", 20, "CS101");
        student2.displayInfo();
        
        // Using setters to modify data
        student1.setName("Sara Mohammadi");
        student1.setAge(22);
        student1.setStudentId("CS102");
        System.out.println("\nAfter using setters:");
        student1.displayInfo();
        
        // ----- 1.2 Accessing fields and methods -----
        System.out.println("\nName from getter: " + student2.getName());
        System.out.println("Age from getter: " + student2.getAge());
        
        // ----- 1.3 Multiple objects of same class -----
        Student student3 = new Student("Reza Karimi", 21, "CS103");
        Student student4 = new Student("Neda Ahmadi", 19, "CS104");
        
        System.out.println("\nMultiple objects:");
        student3.displayInfo();
        student4.displayInfo();
        
        // ----- 1.4 this keyword usage -----
        student2.printWithThis();
        
        
        System.out.println("\n========== Part 2: Inheritance ==========\n");
        
        // ----- 2.1 Single Inheritance -----
        // Person (parent) -> Student (child)
        // Student already extends Person (see class definition)
        
        Person person1 = new Person("Mohammad Hashemi", 35);
        person1.display();
        
        Student student5 = new Student("Zahra Norouzi", 22, "CS105");
        student5.display();  // Overridden method
        student5.study();    // Child-specific method
        
        // ----- 2.2 Multi-level Inheritance -----
        // Person -> Student -> GradStudent
        GradStudent gradStudent = new GradStudent("Hossein Abbasi", 26, "CS106", "Machine Learning");
        gradStudent.display();
        gradStudent.study();
        gradStudent.doResearch();
        
        // ----- 2.3 Using super keyword -----
        System.out.println("\n--- super keyword demo ---");
        gradStudent.callParentMethods();
        
        // ----- 2.4 Inheritance hierarchy -----
        System.out.println("\n--- instanceof operator ---");
        System.out.println("gradStudent instanceof GradStudent: " + (gradStudent instanceof GradStudent));
        System.out.println("gradStudent instanceof Student: " + (gradStudent instanceof Student));
        System.out.println("gradStudent instanceof Person: " + (gradStudent instanceof Person));
        System.out.println("gradStudent instanceof Object: " + (gradStudent instanceof Object));
        
        
        System.out.println("\n========== Part 3: Polymorphism ==========\n");
        
        // ----- 3.1 Polymorphic references (Parent reference, child object) -----
        Person polyRef1 = new Student("Amir Hosseini", 23, "CS107");
        Person polyRef2 = new GradStudent("Maryam Jalili", 28, "CS108", "Data Science");
        
        polyRef1.display();  // Calls Student's display (overridden)
        polyRef2.display();  // Calls GradStudent's display (overridden)
        
        // Can't call child-specific methods through parent reference
        // polyRef1.study();  // ERROR! Person doesn't have study()
        
        // ----- 3.2 Runtime polymorphism (Dynamic method dispatch) -----
        System.out.println("\n--- Runtime polymorphism ---");
        Person[] people = {
            new Person("Simple Person", 30),
            new Student("Student Person", 20, "CS109"),
            new GradStudent("Grad Student", 25, "CS110", "AI")
        };
        
        for (Person p : people) {
            p.display();  // Appropriate version called based on actual object type
            System.out.println();
        }
        
        // ----- 3.3 Polymorphism with method parameters -----
        System.out.println("--- Polymorphic parameters ---");
        printPersonInfo(person1);
        printPersonInfo(student5);
        printPersonInfo(gradStudent);
        
        
        System.out.println("\n========== Part 4: Overloading vs Overriding ==========\n");
        
        // ----- 4.1 Overloading (Compile-time polymorphism) -----
        Calculator calc = new Calculator();
        System.out.println("--- Method Overloading ---");
        System.out.println("add(2, 3): " + calc.add(2, 3));
        System.out.println("add(2, 3, 4): " + calc.add(2, 3, 4));
        System.out.println("add(2.5, 3.7): " + calc.add(2.5, 3.7));
        System.out.println("add(1, 2.5): " + calc.add(1, 2.5));
        
        // ----- 4.2 Overriding (Runtime polymorphism) -----
        System.out.println("\n--- Method Overriding ---");
        Animal animal = new Animal();
        Dog dog = new Dog();
        Cat cat = new Cat();
        
        animal.makeSound();
        dog.makeSound();    // Overridden
        cat.makeSound();    // Overridden
        
        // Polymorphic array with overridden methods
        Animal[] animals = {animal, dog, cat};
        System.out.println("\nPolymorphic sounds:");
        for (Animal a : animals) {
            a.makeSound();
        }
        
        // ----- 4.3 Calling overridden method from parent using super -----
        System.out.println("\n--- super with overriding ---");
        dog.callParentMakeSound();
        
        // ----- 4.4 Return type covariance in overriding -----
        ReturnTypeDemo demo = new ReturnTypeDemo();
        System.out.println("Parent returns: " + demo.getObject());
        
        ReturnTypeChildDemo childDemo = new ReturnTypeChildDemo();
        System.out.println("Child returns: " + childDemo.getObject());  // Returns String (subtype of Object)
        
        
        System.out.println("\n========== Part 5: Constructor Chaining ==========\n");
        
        // Demonstrates order of constructor execution
        System.out.println("Creating C object (extends B extends A):");
        C objC = new C();
        // Output shows: A constructor -> B constructor -> C constructor
        
        
        System.out.println("\n========== Part 6: Static vs Instance (Quick Preview) ==========\n");
        
        // Static members belong to class, not instance
        System.out.println("Static counter before creating objects: " + Counter.getCount());
        
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter c3 = new Counter();
        
        System.out.println("After creating 3 objects: " + Counter.getCount());
        System.out.println("Each object has instanceId: " + c1.getInstanceId() + ", " + c2.getInstanceId() + ", " + c3.getInstanceId());
        
        System.out.println("\n✅ OOP Basics file executed successfully!");
    }
    
    // Polymorphic method parameter
    public static void printPersonInfo(Person p) {
        System.out.print("Printing info: ");
        p.display();
    }
}

// ==================== Class Definitions ====================

// ----- Base class for inheritance demo -----
class Person {
    protected String name;
    protected int age;
    
    // Default constructor
    public Person() {
        this.name = "Unknown";
        this.age = 0;
        System.out.println("Person default constructor called");
    }
    
    // Parameterized constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Person parameterized constructor called");
    }
    
    // Getters and setters
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    // Method to be overridden
    public void display() {
        System.out.println("Person: " + name + ", Age: " + age);
    }
}

// ----- Student class extends Person (Inheritance) -----
class Student extends Person {
    private String studentId;
    
    // Default constructor - calls parent default constructor automatically
    public Student() {
        super();  // optional, compiler adds automatically
        this.studentId = "Not assigned";
        System.out.println("Student default constructor called");
    }
    
    // Parameterized constructor
    public Student(String name, int age, String studentId) {
        super(name, age);  // must be first statement
        this.studentId = studentId;
        System.out.println("Student parameterized constructor called");
    }
    
    public String getStudentId() {
        return studentId;
    }
    
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    
    // Overriding parent's display method
    @Override
    public void display() {
        System.out.println("Student: " + name + ", Age: " + age + ", ID: " + studentId);
    }
    
    // Child-specific method
    public void study() {
        System.out.println(name + " is studying");
    }
    
    // Using 'this' keyword
    public void printWithThis() {
        System.out.println("this.name: " + this.name);
        System.out.println("this.age: " + this.age);
        System.out.println("this.studentId: " + this.studentId);
    }
}

// ----- GradStudent extends Student (Multi-level inheritance) -----
class GradStudent extends Student {
    private String thesisTopic;
    
    public GradStudent(String name, int age, String studentId, String thesisTopic) {
        super(name, age, studentId);
        this.thesisTopic = thesisTopic;
        System.out.println("GradStudent parameterized constructor called");
    }
    
    public String getThesisTopic() {
        return thesisTopic;
    }
    
    public void setThesisTopic(String thesisTopic) {
        this.thesisTopic = thesisTopic;
    }
    
    // Overriding display again
    @Override
    public void display() {
        System.out.println("GradStudent: " + name + ", Age: " + age + 
                           ", ID: " + getStudentId() + ", Thesis: " + thesisTopic);
    }
    
    // Additional method
    public void doResearch() {
        System.out.println(name + " is researching on " + thesisTopic);
    }
    
    // Demonstrating super keyword
    public void callParentMethods() {
        System.out.println("Calling parent display using super:");
        super.display();
        System.out.println("Calling parent study method:");
        super.study();
    }
}

// ----- Class for Overloading demo -----
class Calculator {
    
    // Same method name, different parameters
    public int add(int a, int b) {
        return a + b;
    }
    
    public int add(int a, int b, int c) {
        return a + b + c;
    }
    
    public double add(double a, double b) {
        return a + b;
    }
    
    public double add(int a, double b) {
        return a + b;
    }
}

// ----- Classes for Overriding demo -----
class Animal {
    public void makeSound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Dog barks: Woof! Woof!");
    }
    
    public void callParentMakeSound() {
        super.makeSound();  // Calling parent version
        System.out.println("(Called from Dog class using super)");
    }
}

class Cat extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Cat meows: Meow! Meow!");
    }
}

// ----- Return type covariance demo -----
class ReturnTypeDemo {
    public Object getObject() {
        return new Object();
    }
}

class ReturnTypeChildDemo extends ReturnTypeDemo {
    @Override
    public String getObject() {  // String is subtype of Object (covariant return)
        return "Hello from child";
    }
}

// ----- Constructor chaining demo -----
class A {
    public A() {
        System.out.println("A constructor");
    }
}

class B extends A {
    public B() {
        System.out.println("B constructor");
    }
}

class C extends B {
    public C() {
        System.out.println("C constructor");
    }
}

// ----- Static vs Instance demo -----
class Counter {
    private static int count = 0;  // static variable - shared across all instances
    private int instanceId;        // instance variable - unique per instance
    
    public Counter() {
        count++;
        this.instanceId = count;
    }
    
    public static int getCount() {  // static method
        return count;
    }
    
    public int getInstanceId() {    // instance method
        return instanceId;
    }
}
