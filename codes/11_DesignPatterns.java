// ======================================================
// File: 11_DesignPatterns.java
// Topics: Singleton, Factory, Builder, Observer, Strategy,
//         Decorator, Adapter, Template Method
// ======================================================

import java.util.*;
import java.util.function.*;

public class DesignPatterns {
    
    public static void main(String[] args) {
        
        System.out.println("========== Part 1: Singleton Pattern ==========\n");
        
        // ----- 1.1 Eager initialization singleton -----
        EagerSingleton eager1 = EagerSingleton.getInstance();
        EagerSingleton eager2 = EagerSingleton.getInstance();
        System.out.println("Eager Singleton - same instance? " + (eager1 == eager2));
        
        // ----- 1.2 Lazy initialization (thread-safe) -----
        LazySingleton lazy1 = LazySingleton.getInstance();
        LazySingleton lazy2 = LazySingleton.getInstance();
        System.out.println("Lazy Singleton - same instance? " + (lazy1 == lazy2));
        
        // ----- 1.3 Bill Pugh Singleton (inner static class) -----
        BillPughSingleton bp1 = BillPughSingleton.getInstance();
        BillPughSingleton bp2 = BillPughSingleton.getInstance();
        System.out.println("Bill Pugh Singleton - same instance? " + (bp1 == bp2));
        
        // ----- 1.4 Enum Singleton (most robust) -----
        EnumSingleton enum1 = EnumSingleton.INSTANCE;
        EnumSingleton enum2 = EnumSingleton.INSTANCE;
        enum1.doSomething();
        System.out.println("Enum Singleton - same instance? " + (enum1 == enum2));
        
        
        System.out.println("\n========== Part 2: Factory Pattern ==========\n");
        
        VehicleFactory factory = new VehicleFactory();
        
        Vehicle car = factory.createVehicle("car");
        car.drive();
        
        Vehicle bike = factory.createVehicle("bike");
        bike.drive();
        
        Vehicle truck = factory.createVehicle("truck");
        truck.drive();
        
        // ----- 2.2 Abstract Factory Pattern -----
        System.out.println("\n--- Abstract Factory ---");
        
        GUIFactory windowsFactory = new WindowsFactory();
        Button windowsButton = windowsFactory.createButton();
        windowsButton.render();
        
        GUIFactory macFactory = new MacFactory();
        Button macButton = macFactory.createButton();
        macButton.render();
        
        
        System.out.println("\n========== Part 3: Builder Pattern ==========\n");
        
        // ----- 3.1 Basic builder -----
        User user1 = new User.Builder()
            .setName("Ali Rezaei")
            .setAge(25)
            .setEmail("ali@example.com")
            .setPhone("09121234567")
            .build();
        
        System.out.println("User 1: " + user1);
        
        // ----- 3.2 Builder with only required fields -----
        User user2 = new User.Builder()
            .setName("Sara Mohammadi")
            .setAge(30)
            .build();
        
        System.out.println("User 2: " + user2);
        
        // ----- 3.3 Pizza builder example -----
        Pizza pizza = new Pizza.PizzaBuilder("Large")
            .cheese(true)
            .pepperoni(true)
            .mushrooms(true)
            .build();
        
        System.out.println("Pizza: " + pizza);
        
        
        System.out.println("\n========== Part 4: Observer Pattern ==========\n");
        
        WeatherStation weatherStation = new WeatherStation();
        
        PhoneDisplay phoneDisplay = new PhoneDisplay();
        TVDisplay tvDisplay = new TVDisplay();
        
        weatherStation.addObserver(phoneDisplay);
        weatherStation.addObserver(tvDisplay);
        
        weatherStation.setTemperature(25.5f);
        weatherStation.setTemperature(28.0f);
        
        weatherStation.removeObserver(tvDisplay);
        weatherStation.setTemperature(22.0f);
        
        
        System.out.println("\n========== Part 5: Strategy Pattern ==========\n");
        
        ShoppingCart cart = new ShoppingCart();
        
        // Pay with credit card
        cart.setPaymentStrategy(new CreditCardPayment("1234-5678-9012-3456", "Ali Rezaei"));
        cart.checkout(500.0);
        
        // Pay with PayPal
        cart.setPaymentStrategy(new PayPalPayment("ali@example.com"));
        cart.checkout(250.0);
        
        // Pay with cryptocurrency
        cart.setPaymentStrategy(new CryptoPayment("1A2B3C4D5E6F"));
        cart.checkout(1000.0);
        
        
        System.out.println("\n========== Part 6: Decorator Pattern ==========\n");
        
        Coffee simpleCoffee = new SimpleCoffee();
        System.out.println(simpleCoffee.getDescription() + " - Cost: $" + simpleCoffee.getCost());
        
        Coffee milkCoffee = new MilkDecorator(simpleCoffee);
        System.out.println(milkCoffee.getDescription() + " - Cost: $" + milkCoffee.getCost());
        
        Coffee sugarMilkCoffee = new SugarDecorator(milkCoffee);
        System.out.println(sugarMilkCoffee.getDescription() + " - Cost: $" + sugarMilkCoffee.getCost());
        
        Coffee fullyDecorated = new WhippedCreamDecorator(new SugarDecorator(new MilkDecorator(new SimpleCoffee())));
        System.out.println(fullyDecorated.getDescription() + " - Cost: $" + fullyDecorated.getCost());
        
        
        System.out.println("\n========== Part 7: Adapter Pattern ==========\n");
        
        // Old system uses OldPrinter
        OldPrinter oldPrinter = new OldPrinter();
        oldPrinter.printOld("Hello World");
        
        // New system expects ModernPrinter interface
        ModernPrinter adapter = new PrinterAdapter(oldPrinter);
        adapter.print("Hello World via Adapter");
        
        // Another example: Media player adapter
        AudioPlayer audioPlayer = new AudioPlayer();
        audioPlayer.play("mp3", "song.mp3");
        audioPlayer.play("mp4", "video.mp4");
        audioPlayer.play("vlc", "movie.vlc");
        audioPlayer.play("avi", "unknown.avi");
        
        
        System.out.println("\n========== Part 8: Template Method Pattern ==========\n");
        
        DataProcessor csvProcessor = new CSVProcessor();
        csvProcessor.process();
        
        DataProcessor jsonProcessor = new JSONProcessor();
        jsonProcessor.process();
        
        DataProcessor xmlProcessor = new XMLProcessor();
        xmlProcessor.process();
        
        
        System.out.println("\n========== Part 9: Additional Pattern Examples ==========\n");
        
        // ----- 9.1 Prototype Pattern (cloning) -----
        System.out.println("--- Prototype Pattern ---");
        PrototypeRegistry registry = new PrototypeRegistry();
        
        Shape clonedCircle = registry.getShape("circle");
        if (clonedCircle != null) clonedCircle.draw();
        
        Shape clonedRectangle = registry.getShape("rectangle");
        if (clonedRectangle != null) clonedRectangle.draw();
        
        // ----- 9.2 Command Pattern -----
        System.out.println("\n--- Command Pattern ---");
        Light light = new Light();
        Command turnOn = new TurnOnCommand(light);
        Command turnOff = new TurnOffCommand(light);
        
        RemoteControl remote = new RemoteControl();
        remote.setCommand(turnOn);
        remote.pressButton();
        remote.setCommand(turnOff);
        remote.pressButton();
        
        // ----- 9.3 Chain of Responsibility -----
        System.out.println("\n--- Chain of Responsibility ---");
        LogProcessor loggerChain = new InfoLogProcessor(new DebugLogProcessor(new ErrorLogProcessor(null)));
        
        loggerChain.log(LogLevel.INFO, "This is an info message");
        loggerChain.log(LogLevel.DEBUG, "This is a debug message");
        loggerChain.log(LogLevel.ERROR, "This is an error message");
        
        System.out.println("\n✅ DesignPatterns file executed successfully!");
    }
}

// ==================== Singleton Pattern Implementations ====================

class EagerSingleton {
    private static final EagerSingleton INSTANCE = new EagerSingleton();
    
    private EagerSingleton() {}
    
    public static EagerSingleton getInstance() {
        return INSTANCE;
    }
}

class LazySingleton {
    private static volatile LazySingleton instance;
    
    private LazySingleton() {}
    
    public static LazySingleton getInstance() {
        if (instance == null) {
            synchronized (LazySingleton.class) {
                if (instance == null) {
                    instance = new LazySingleton();
                }
            }
        }
        return instance;
    }
}

class BillPughSingleton {
    private BillPughSingleton() {}
    
    private static class SingletonHelper {
        private static final BillPughSingleton INSTANCE = new BillPughSingleton();
    }
    
    public static BillPughSingleton getInstance() {
        return SingletonHelper.INSTANCE;
    }
}

enum EnumSingleton {
    INSTANCE;
    
    public void doSomething() {
        System.out.println("Enum Singleton doing something");
    }
}

// ==================== Factory Pattern ====================

interface Vehicle {
    void drive();
}

class Car implements Vehicle {
    @Override
    public void drive() {
        System.out.println("Driving a car");
    }
}

class Bike implements Vehicle {
    @Override
    public void drive() {
        System.out.println("Riding a bike");
    }
}

class Truck implements Vehicle {
    @Override
    public void drive() {
        System.out.println("Driving a truck");
    }
}

class VehicleFactory {
    public Vehicle createVehicle(String type) {
        switch (type.toLowerCase()) {
            case "car": return new Car();
            case "bike": return new Bike();
            case "truck": return new Truck();
            default: throw new IllegalArgumentException("Unknown vehicle type: " + type);
        }
    }
}

// Abstract Factory Pattern
interface Button {
    void render();
}

class WindowsButton implements Button {
    @Override
    public void render() {
        System.out.println("Rendering Windows style button");
    }
}

class MacButton implements Button {
    @Override
    public void render() {
        System.out.println("Rendering Mac style button");
    }
}

interface GUIFactory {
    Button createButton();
}

class WindowsFactory implements GUIFactory {
    @Override
    public Button createButton() {
        return new WindowsButton();
    }
}

class MacFactory implements GUIFactory {
    @Override
    public Button createButton() {
        return new MacButton();
    }
}

// ==================== Builder Pattern ====================

class User {
    private final String name;
    private final int age;
    private final String email;
    private final String phone;
    private final String address;
    
    private User(Builder builder) {
        this.name = builder.name;
        this.age = builder.age;
        this.email = builder.email;
        this.phone = builder.phone;
        this.address = builder.address;
    }
    
    public static class Builder {
        private String name;
        private int age;
        private String email;
        private String phone;
        private String address;
        
        public Builder setName(String name) {
            this.name = name;
            return this;
        }
        
        public Builder setAge(int age) {
            this.age = age;
            return this;
        }
        
        public Builder setEmail(String email) {
            this.email = email;
            return this;
        }
        
        public Builder setPhone(String phone) {
            this.phone = phone;
            return this;
        }
        
        public Builder setAddress(String address) {
            this.address = address;
            return this;
        }
        
        public User build() {
            return new User(this);
        }
    }
    
    @Override
    public String toString() {
        return "User{name='" + name + "', age=" + age + ", email='" + email +
