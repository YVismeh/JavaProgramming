// ======================================================
// File: 06_FileIO_DateTime.java
// Topics: File I/O, BufferedReader, BufferedWriter, FileReader, FileWriter,
//         Object Serialization, Date & Time API (LocalDate, LocalTime, LocalDateTime,
//         DateTimeFormatter, Period, Duration)
// ======================================================

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.time.*;
import java.time.format.*;
import java.time.temporal.*;

public class FileIO_DateTime {
    
    public static void main(String[] args) {
        
        System.out.println("========== Part 1: File Writing ==========\n");
        
        // ----- 1.1 FileWriter (simple text writing) -----
        try (FileWriter writer = new FileWriter("output.txt")) {
            writer.write("Hello Java File I/O!\n");
            writer.write("This is line 2.\n");
            writer.write("Line 3 - Learning is fun!\n");
            System.out.println("File 'output.txt' created and written successfully");
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
        
        // ----- 1.2 BufferedWriter (more efficient for multiple writes) -----
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("buffered_output.txt"))) {
            String[] lines = {"Apple", "Banana", "Cherry", "Date", "Elderberry"};
            for (String line : lines) {
                bw.write(line);
                bw.newLine();  // Platform independent line separator
            }
            System.out.println("Buffered file written with " + lines.length + " lines");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // ----- 1.3 Files.write() utility (Java 7+) - simplest way -----
        List<String> fruitList = Arrays.asList("Mango", "Orange", "Papaya", "Kiwi");
        try {
            Files.write(Paths.get("simple_output.txt"), fruitList);
            System.out.println("Simple file written using Files utility");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        
        System.out.println("\n========== Part 2: File Reading ==========\n");
        
        // ----- 2.1 FileReader (simple reading) -----
        System.out.println("--- Reading with FileReader ---");
        try (FileReader reader = new FileReader("output.txt")) {
            int character;
            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // ----- 2.2 BufferedReader (reading line by line - recommended) -----
        System.out.println("\n--- Reading with BufferedReader ---");
        try (BufferedReader br = new BufferedReader(new FileReader("buffered_output.txt"))) {
            String line;
            int lineNum = 1;
            while ((line = br.readLine()) != null) {
                System.out.println("Line " + lineNum + ": " + line);
                lineNum++;
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // ----- 2.3 Files.readAllLines() (reads entire file at once) -----
        System.out.println("\n--- Reading all lines at once ---");
        try {
            List<String> allLines = Files.readAllLines(Paths.get("simple_output.txt"));
            System.out.println("File contains " + allLines.size() + " lines:");
            for (String line : allLines) {
                System.out.println("  " + line);
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // ----- 2.4 Reading with Scanner -----
        System.out.println("\n--- Reading with Scanner ---");
        try (Scanner scanner = new Scanner(new File("output.txt"))) {
            while (scanner.hasNextLine()) {
                System.out.println("Scanner: " + scanner.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
        
        
        System.out.println("\n========== Part 3: File & Directory Operations ==========\n");
        
        // ----- 3.1 Checking file properties -----
        File file = new File("output.txt");
        if (file.exists()) {
            System.out.println("File name: " + file.getName());
            System.out.println("Absolute path: " + file.getAbsolutePath());
            System.out.println("File size: " + file.length() + " bytes");
            System.out.println("Readable: " + file.canRead());
            System.out.println("Writable: " + file.canWrite());
            System.out.println("Is directory: " + file.isDirectory());
        }
        
        // ----- 3.2 Creating directory -----
        File dir = new File("test_directory");
        if (!dir.exists()) {
            boolean created = dir.mkdir();
            System.out.println("\nDirectory created: " + created);
        }
        
        // ----- 3.3 Listing files in directory -----
        System.out.println("\nFiles in current directory:");
        File currentDir = new File(".");
        File[] files = currentDir.listFiles();
        if (files != null) {
            for (File f : files) {
                if (f.isDirectory()) {
                    System.out.println("[DIR]  " + f.getName());
                } else if (f.getName().endsWith(".txt")) {
                    System.out.println("[TXT]  " + f.getName());
                } else {
                    System.out.println("[FILE] " + f.getName());
                }
            }
        }
        
        // ----- 3.4 Deleting file -----
        File tempFile = new File("temp.txt");
        try (FileWriter w = new FileWriter(tempFile)) {
            w.write("Temporary content");
        } catch (IOException e) {}
        
        if (tempFile.delete()) {
            System.out.println("\nTemporary file deleted");
        }
        
        
        System.out.println("\n========== Part 4: Object Serialization ==========\n");
        
        // ----- 4.1 Serializing object (writing object to file) -----
        Person p1 = new Person("Ali Rezaei", 25, "123456789");
        Person p2 = new Person("Sara Mohammadi", 30, "987654321");
        
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("persons.ser"))) {
            oos.writeObject(p1);
            oos.writeObject(p2);
            System.out.println("Objects serialized to persons.ser");
        } catch (IOException e) {
            System.out.println("Serialization error: " + e.getMessage());
        }
        
        // ----- 4.2 Deserializing object (reading object from file) -----
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("persons.ser"))) {
            Person readP1 = (Person) ois.readObject();
            Person readP2 = (Person) ois.readObject();
            System.out.println("\nDeserialized objects:");
            System.out.println("  " + readP1);
            System.out.println("  " + readP2);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Deserialization error: " + e.getMessage());
        }
        
        
        System.out.println("\n========== Part 5: LocalDate (Date without time) ==========\n");
        
        // ----- 5.1 Creating LocalDate -----
        LocalDate today = LocalDate.now();
        LocalDate specificDate = LocalDate.of(2025, 12, 25);
        LocalDate parsedDate = LocalDate.parse("2025-03-15");  // ISO format: yyyy-MM-dd
        
        System.out.println("Today: " + today);
        System.out.println("Specific date: " + specificDate);
        System.out.println("Parsed date: " + parsedDate);
        
        // ----- 5.2 Getting date components -----
        System.out.println("\nDate components:");
        System.out.println("  Year: " + today.getYear());
        System.out.println("  Month: " + today.getMonth());  // Enum
        System.out.println("  Month value: " + today.getMonthValue());
        System.out.println("  Day of month: " + today.getDayOfMonth());
        System.out.println("  Day of week: " + today.getDayOfWeek());
        System.out.println("  Day of year: " + today.getDayOfYear());
        
        // ----- 5.3 Modifying dates -----
        LocalDate nextWeek = today.plusWeeks(1);
        LocalDate nextMonth = today.plusMonths(1);
        LocalDate nextYear = today.plusYears(1);
        LocalDate lastMonth = today.minusMonths(1);
        
        System.out.println("\nDate modifications:");
        System.out.println("  Next week: " + nextWeek);
        System.out.println("  Next month: " + nextMonth);
        System.out.println("  Next year: " + nextYear);
        System.out.println("  Last month: " + lastMonth);
        
        // ----- 5.4 Comparing dates -----
        LocalDate date1 = LocalDate.of(2025, 1, 15);
        LocalDate date2 = LocalDate.of(2025, 6, 20);
        
        System.out.println("\nDate comparison:");
        System.out.println("isAfter: " + date2.isAfter(date1));
        System.out.println("isBefore: " + date1.isBefore(date2));
        System.out.println("isEqual: " + date1.isEqual(LocalDate.of(2025, 1, 15)));
        
        // ----- 5.5 Leap year check -----
        System.out.println("\nLeap year check:");
        System.out.println("2024 is leap: " + LocalDate.of(2024, 1, 1).isLeapYear());
        System.out.println("2025 is leap: " + LocalDate.of(2025, 1, 1).isLeapYear());
        
        // ----- 5.6 Adjusters -----
        LocalDate firstDayOfMonth = today.withDayOfMonth(1);
        LocalDate lastDayOfMonth = today.with(TemporalAdjusters.lastDayOfMonth());
        LocalDate nextMonday = today.with(TemporalAdjusters.next(DayOfWeek.MONDAY));
        
        System.out.println("\nDate adjusters:");
        System.out.println("  First day of month: " + firstDayOfMonth);
        System.out.println("  Last day of month: " + lastDayOfMonth);
        System.out.println("  Next Monday: " + nextMonday);
        
        
        System.out.println("\n========== Part 6: LocalTime (Time without date) ==========\n");
        
        // ----- 6.1 Creating LocalTime -----
        LocalTime now = LocalTime.now();
        LocalTime specificTime = LocalTime.of(14, 30, 45);
        LocalTime parsedTime = LocalTime.parse("15:45:30");
        
        System.out.println("Current time: " + now);
        System.out.println("Specific time: " + specificTime);
        System.out.println("Parsed time: " + parsedTime);
        
        // ----- 6.2 Getting time components -----
        System.out.println("\nTime components:");
        System.out.println("  Hour: " + now.getHour());
        System.out.println("  Minute: " + now.getMinute());
        System.out.println("  Second: " + now.getSecond());
        System.out.println("  Nano: " + now.getNano());
        
        // ----- 6.3 Modifying times -----
        LocalTime in2Hours = now.plusHours(2);
        LocalTime halfHourLater = now.plusMinutes(30);
        LocalTime minus10Seconds = now.minusSeconds(10);
        
        System.out.println("\nTime modifications:");
        System.out.println("  In 2 hours: " + in2Hours);
        System.out.println("  Half hour later: " + halfHourLater);
        System.out.println("  Minus 10 seconds: " + minus10Seconds);
        
        // ----- 6.4 Comparing times -----
        System.out.println("\nTime comparison:");
        System.out.println("isAfter: " + specificTime.isAfter(LocalTime.of(12, 0)));
        System.out.println("isBefore: " + specificTime.isBefore(LocalTime.of(18, 0)));
        
        
        System.out.println("\n========== Part 7: LocalDateTime (Date + Time) ==========\n");
        
        // ----- 7.1 Creating LocalDateTime -----
        LocalDateTime currentDateTime = LocalDateTime.now();
        LocalDateTime specificDateTime = LocalDateTime.of(2025, 12, 25, 18, 30, 0);
        LocalDateTime parsedDateTime = LocalDateTime.parse("2025-12-25T18:30:00");
        
        System.out.println("Current DateTime: " + currentDateTime);
        System.out.println("Specific DateTime: " + specificDateTime);
        System.out.println("Parsed DateTime: " + parsedDateTime);
        
        // ----- 7.2 Combining date and time -----
        LocalDateTime combined = LocalDate.of(2025, 6, 15).atTime(LocalTime.of(14, 30));
        System.out.println("Combined date + time: " + combined);
        
        // ----- 7.3 Extracting date and time -----
        LocalDate datePart = currentDateTime.toLocalDate();
        LocalTime timePart = currentDateTime.toLocalTime();
        System.out.println("Date part: " + datePart);
        System.out.println("Time part: " + timePart);
        
        
        System.out.println("\n========== Part 8: DateTimeFormatter ==========\n");
        
        // ----- 8.1 Predefined formatters -----
        LocalDateTime dt = LocalDateTime.now();
        System.out.println("ISO_DATE: " + dt.format(DateTimeFormatter.ISO_DATE));
        System.out.println("ISO_TIME: " + dt.format(DateTimeFormatter.ISO_TIME));
        System.out.println("ISO_DATE_TIME: " + dt.format(DateTimeFormatter.ISO_DATE_TIME));
        
        // ----- 8.2 Custom formatters -----
        DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        DateTimeFormatter formatter3 = DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy");
        DateTimeFormatter formatter4 = DateTimeFormatter.ofPattern("hh:mm a");
        
        System.out.println("\nCustom formats:");
        System.out.println("  dd/MM/yyyy: " + LocalDate.now().format(formatter1));
        System.out.println("  dd-MM-yyyy HH:mm:ss: " + LocalDateTime.now().format(formatter2));
        System.out.println("  EEEE, MMMM d, yyyy: " + LocalDate.now().format(formatter3));
        System.out.println("  hh:mm a: " + LocalTime.now().format(formatter4));
        
        // ----- 8.3 Parsing with custom formatter -----
        String dateString = "25/12/2025";
        LocalDate parsedCustom = LocalDate.parse(dateString, formatter1);
        System.out.println("\nParsed custom format: " + parsedCustom);
        
        // ----- 8.4 Using Locale for different languages -----
        DateTimeFormatter germanFormatter = DateTimeFormatter.ofPattern("EEEE, d. MMMM yyyy", Locale.GERMAN);
        System.out.println("German format: " + LocalDate.now().format(germanFormatter));
        
        
        System.out.println("\n========== Part 9: Period and Duration ==========\n");
        
        // ----- 9.1 Period (date-based amount of time) -----
        LocalDate birthDate = LocalDate.of(1995, 6, 15);
        LocalDate currentDate = LocalDate.now();
        
        Period age = Period.between(birthDate, currentDate);
        System.out.println("Age: " + age.getYears() + " years, " + 
                           age.getMonths() + " months, " + 
                           age.getDays() + " days");
        
        // Creating period manually
        Period period = Period.of(2, 3, 15);  // 2 years, 3 months, 15 days
        LocalDate futureDate = currentDate.plus(period);
        System.out.println("After 2 years 3 months 15 days: " + futureDate);
        
        // ----- 9.2 Duration (time-based amount of time) -----
        LocalTime start = LocalTime.of(9, 0, 0);
        LocalTime end = LocalTime.of(17, 30, 0);
        
        Duration workDuration = Duration.between(start, end);
        System.out.println("\nWork duration: " + workDuration.toHours() + " hours and " + 
                           workDuration.toMinutesPart() + " minutes");
        
        // Creating duration manually
        Duration duration = Duration.ofHours(3).plusMinutes(30);
        System.out.println("3 hours 30 minutes in minutes: " + duration.toMinutes());
        
        // ----- 9.3 ChronoUnit for precise differences -----
        long daysBetween = ChronoUnit.DAYS.between(birthDate, currentDate);
        long monthsBetween = ChronoUnit.MONTHS.between(birthDate, currentDate);
        long hoursBetween = ChronoUnit.HOURS.between(LocalTime.of(9, 0), LocalTime.of(17, 0));
        
        System.out.println("\nChronoUnit:");
        System.out.println("  Days between: " + daysBetween);
        System.out.println("  Months between: " + monthsBetween);
        System.out.println("  Hours between: " + hoursBetween);
        
        
        System.out.println("\n========== Part 10: Working with Timestamps ==========\n");
        
        // ----- 10.1 Instant (machine-readable timestamp) -----
        Instant nowInstant = Instant.now();
        System.out.println("Current instant: " + nowInstant);
        System.out.println("Epoch second: " + nowInstant.getEpochSecond());
        System.out.println("Nano: " + nowInstant.getNano());
        
        // ----- 10.2 Converting between Instant and LocalDateTime -----
        ZoneId zone = ZoneId.systemDefault();
        LocalDateTime fromInstant = LocalDateTime.ofInstant(nowInstant, zone);
        System.out.println("Instant to LocalDateTime: " + fromInstant);
        
        // ----- 10.3 Clock -----
        Clock clock = Clock.systemUTC();
        System.out.println("UTC time via Clock: " + LocalDateTime.now(clock));
        
        System.out.println("\n✅ FileIO_DateTime file executed successfully!");
    }
}

// Serializable class for object I/O demo
class Person implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String name;
    private int age;
    private String ssn;  // Social Security Number
    
    public Person(String name, int age, String ssn) {
        this.name = name;
        this.age = age;
        this.ssn = ssn;
    }
    
    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + ", ssn='" + ssn + "'}";
    }
}
