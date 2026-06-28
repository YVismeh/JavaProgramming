// ======================================================
// File: 10_Multithreading.java
// Topics: Thread, Runnable, Thread States, Synchronization, 
//         wait/notify, ExecutorService, Future, Callable, Concurrent Collections
// ======================================================

import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.concurrent.locks.*;
import java.util.*;

public class Multithreading {
    
    public static void main(String[] args) {
        
        System.out.println("========== Part 1: Creating Threads ==========\n");
        
        // ----- 1.1 Extending Thread class -----
        System.out.println("--- Extending Thread ---");
        MyThread t1 = new MyThread("Thread-1");
        MyThread t2 = new MyThread("Thread-2");
        t1.start();
        t2.start();
        
        // Wait a bit for threads to finish
        try { Thread.sleep(500); } catch (InterruptedException e) {}
        
        // ----- 1.2 Implementing Runnable interface -----
        System.out.println("\n--- Implementing Runnable ---");
        Thread r1 = new Thread(new MyRunnable(), "Runnable-1");
        Thread r2 = new Thread(new MyRunnable(), "Runnable-2");
        r1.start();
        r2.start();
        
        try { Thread.sleep(500); } catch (InterruptedException e) {}
        
        // ----- 1.3 Lambda expression (Java 8+) -----
        System.out.println("\n--- Lambda Runnable ---");
        Thread lambdaThread = new Thread(() -> {
            for (int i = 0; i < 3; i++) {
                System.out.println(Thread.currentThread().getName() + ": Count " + i);
                try { Thread.sleep(100); } catch (InterruptedException e) {}
            }
        }, "Lambda-Thread");
        lambdaThread.start();
        
        try { Thread.sleep(500); } catch (InterruptedException e) {}
        
        // ----- 1.4 Thread with name and priority -----
        System.out.println("\n--- Thread Priorities ---");
        Thread highPriority = new Thread(() -> {
            for (int i = 0; i < 3; i++) {
                System.out.println("High priority thread - " + i);
            }
        });
        Thread lowPriority = new Thread(() -> {
            for (int i = 0; i < 3; i++) {
                System.out.println("Low priority thread - " + i);
            }
        });
        
        highPriority.setPriority(Thread.MAX_PRIORITY);  // 10
        lowPriority.setPriority(Thread.MIN_PRIORITY);   // 1
        highPriority.start();
        lowPriority.start();
        
        try { Thread.sleep(500); } catch (InterruptedException e) {}
        
        
        System.out.println("\n========== Part 2: Thread Methods ==========\n");
        
        // ----- 2.1 sleep() -----
        System.out.println("--- sleep() demo ---");
        Thread sleepThread = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println("Sleep thread: iteration " + i);
                try {
                    Thread.sleep(500);  // Sleep for 500ms
                } catch (InterruptedException e) {
                    System.out.println("Sleep interrupted");
                }
            }
        });
        sleepThread.start();
        
        try { Thread.sleep(1600); } catch (InterruptedException e) {}
        
        // ----- 2.2 join() - wait for thread to finish -----
        System.out.println("\n--- join() demo ---");
        Thread joinThread = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println("Join thread: working " + i);
                try { Thread.sleep(200); } catch (InterruptedException e) {}
            }
            System.out.println("Join thread finished");
        });
        
        joinThread.start();
        try {
            joinThread.join();  // Main thread waits for joinThread to finish
            System.out.println("Main thread continues after join()");
        } catch (InterruptedException e) {}
        
        // ----- 2.3 interrupt() -----
        System.out.println("\n--- interrupt() demo ---");
        Thread interruptThread = new Thread(() -> {
            try {
                Thread.sleep(5000);  // Long sleep
            } catch (InterruptedException e) {
                System.out.println("Interrupt thread was interrupted!");
            }
            System.out.println("Interrupt thread exiting");
        });
        interruptThread.start();
        
        try { Thread.sleep(500); } catch (InterruptedException e) {}
        interruptThread.interrupt();  // Interrupt the thread
        
        // ----- 2.4 yield() - hint to scheduler -----
        System.out.println("\n--- yield() demo (hint only) ---");
        Thread producer = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Producer: " + i);
                Thread.yield();  // Give chance to other threads
            }
        });
        Thread consumer = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Consumer: " + i);
                Thread.yield();
            }
        });
        producer.start();
        consumer.start();
        
        try { Thread.sleep(500); } catch (InterruptedException e) {}
        
        // ----- 2.5 currentThread() and thread info -----
        System.out.println("\n--- Current Thread Info ---");
        Thread current = Thread.currentThread();
        System.out.println("Current thread: " + current.getName());
        System.out.println("Thread ID: " + current.getId());
        System.out.println("Priority: " + current.getPriority());
        System.out.println("State: " + current.getState());
        System.out.println("Is alive: " + current.isAlive());
        System.out.println("Is daemon: " + current.isDaemon());
        
        
        System.out.println("\n========== Part 3: Synchronization ==========\n");
        
        // ----- 3.1 Without synchronization (race condition) -----
        System.out.println("--- Without Synchronization (Race Condition) ---");
        Counter unsafeCounter = new Counter();
        Runnable unsafeTask = () -> {
            for (int i = 0; i < 1000; i++) {
                unsafeCounter.increment();
            }
        };
        
        Thread ut1 = new Thread(unsafeTask);
        Thread ut2 = new Thread(unsafeTask);
        Thread ut3 = new Thread(unsafeTask);
        
        ut1.start();
        ut2.start();
        ut3.start();
        
        try {
            ut1.join();
            ut2.join();
            ut3.join();
        } catch (InterruptedException e) {}
        
        System.out.println("Unsafe counter (expected 3000): " + unsafeCounter.getValue());
        
        // ----- 3.2 With synchronized method -----
        System.out.println("\n--- With synchronized method ---");
        SynchronizedCounter syncCounter = new SynchronizedCounter();
        Runnable syncTask = () -> {
            for (int i = 0; i < 1000; i++) {
                syncCounter.increment();
            }
        };
        
        Thread st1 = new Thread(syncTask);
        Thread st2 = new Thread(syncTask);
        Thread st3 = new Thread(syncTask);
        
        st1.start();
        st2.start();
        st3.start();
        
        try {
            st1.join();
            st2.join();
            st3.join();
        } catch (InterruptedException e) {}
        
        System.out.println("Synchronized counter (expected 3000): " + syncCounter.getValue());
        
        // ----- 3.3 synchronized block -----
        System.out.println("\n--- synchronized block ---");
        BankAccount account = new BankAccount(1000);
        
        Runnable depositTask = () -> {
            for (int i = 0; i < 10; i++) {
                account.deposit(100);
            }
        };
        
        Runnable withdrawTask = () -> {
            for (int i = 0; i < 10; i++) {
                account.withdraw(50);
            }
        };
        
        Thread dt1 = new Thread(depositTask);
        Thread dt2 = new Thread(depositTask);
        Thread wt1 = new Thread(withdrawTask);
        Thread wt2 = new Thread(withdrawTask);
        
        dt1.start();
        dt2.start();
        wt1.start();
        wt2.start();
        
        try {
            dt1.join();
            dt2.join();
            wt1.join();
            wt2.join();
        } catch (InterruptedException e) {}
        
        System.out.println("Final balance: " + account.getBalance());
        
        // ----- 3.4 ReentrantLock (explicit lock) -----
        System.out.println("\n--- ReentrantLock ---");
        LockCounter lockCounter = new LockCounter();
        Runnable lockTask = () -> {
            for (int i = 0; i < 1000; i++) {
                lockCounter.increment();
            }
        };
        
        Thread lt1 = new Thread(lockTask);
        Thread lt2 = new Thread(lockTask);
        Thread lt3 = new Thread(lockTask);
        
        lt1.start();
        lt2.start();
        lt3.start();
        
        try {
            lt1.join();
            lt2.join();
            lt3.join();
        } catch (InterruptedException e) {}
        
        System.out.println("Lock counter: " + lockCounter.getValue());
        
        // ----- 3.5 Atomic variables (lock-free) -----
        System.out.println("\n--- AtomicInteger (lock-free) ---");
        AtomicCounter atomicCounter = new AtomicCounter();
        Runnable atomicTask = () -> {
            for (int i = 0; i < 1000; i++) {
                atomicCounter.increment();
            }
        };
        
        Thread at1 = new Thread(atomicTask);
        Thread at2 = new Thread(atomicTask);
        Thread at3 = new Thread(atomicTask);
        
        at1.start();
        at2.start();
        at3.start();
        
        try {
            at1.join();
            at2.join();
            at3.join();
        } catch (InterruptedException e) {}
        
        System.out.println("Atomic counter: " + atomicCounter.getValue());
        
        
        System.out.println("\n========== Part 4: wait() and notify() ==========\n");
        
        // Producer-Consumer using wait/notify
        Queue<Integer> queue = new LinkedList<>();
        int capacity = 5;
        
        Object lock = new Object();
        
        Thread producer = new Thread(() -> {
            int value = 0;
            for (int i = 0; i < 10; i++) {
                synchronized (lock) {
                    while (queue.size() == capacity) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {}
                    }
                    queue.add(value);
                    System.out.println("Produced: " + value);
                    value++;
                    lock.notify();
                }
                try { Thread.sleep(100); } catch (InterruptedException e) {}
            }
        });
        
        Thread consumer = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                synchronized (lock) {
                    while (queue.isEmpty()) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {}
                    }
                    int val = queue.remove();
                    System.out.println("Consumed: " + val);
                    lock.notify();
                }
                try { Thread.sleep(150); } catch (InterruptedException e) {}
            }
        });
        
        producer.start();
        consumer.start();
        
        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {}
        
        
        System.out.println("\n========== Part 5: ExecutorService (Thread Pool) ==========\n");
        
        // ----- 5.1 Fixed thread pool -----
        System.out.println("--- Fixed Thread Pool (3 threads) ---");
        ExecutorService fixedPool = Executors.newFixedThreadPool(3);
        
        for (int i = 1; i <= 6; i++) {
            final int taskId = i;
            fixedPool.submit(() -> {
                System.out.println(Thread.currentThread().getName() + " executing task " + taskId);
                try { Thread.sleep(500); } catch (InterruptedException e) {}
            });
        }
        
        fixedPool.shutdown();
        try {
            fixedPool.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {}
        
        // ----- 5.2 Cached thread pool (creates threads as needed) -----
        System.out.println("\n--- Cached Thread Pool ---");
        ExecutorService cachedPool = Executors.newCachedThreadPool();
        
        for (int i = 1; i <= 5; i++) {
            final int taskId = i;
            cachedPool.submit(() -> {
                System.out.println(Thread.currentThread().getName() + " - Task " + taskId);
                try { Thread.sleep(200); } catch (InterruptedException e) {}
            });
        }
        
        cachedPool.shutdown();
        try {
            cachedPool.awaitTermination(3, TimeUnit.SECONDS);
        } catch (InterruptedException e) {}
        
        // ----- 5.3 Single thread executor -----
        System.out.println("\n--- Single Thread Executor ---");
        ExecutorService singlePool = Executors.newSingleThreadExecutor();
        
        for (int i = 1; i <= 3; i++) {
            final int taskId = i;
            singlePool.submit(() -> {
                System.out.println(Thread.currentThread().getName() + " - Task " + taskId);
            });
        }
        
        singlePool.shutdown();
        
        // ----- 5.4 Scheduled thread pool -----
        System.out.println("\n--- Scheduled Thread Pool ---");
        ScheduledExecutorService scheduledPool = Executors.newScheduledThreadPool(2);
        
        scheduledPool.schedule(() -> {
            System.out.println("Delayed task executed after 1 second");
        }, 1, TimeUnit.SECONDS);
        
        scheduledPool.scheduleAtFixedRate(() -> {
            System.out.println("Periodic task every 2 seconds");
        }, 2, 2, TimeUnit.SECONDS);
        
        // Let it run for a few seconds
        try { Thread.sleep(5000); } catch (InterruptedException e) {}
        scheduledPool.shutdown();
        
        
        System.out.println("\n========== Part 6: Callable and Future ==========\n");
        
        // ----- 6.1 Callable (returns result, can throw exception) -----
        ExecutorService callablePool = Executors.newFixedThreadPool(3);
        
        Callable<Integer> task1 = () -> {
            Thread.sleep(1000);
            return 100;
        };
        
        Callable<Integer> task2 = () -> {
            Thread.sleep(500);
            return 200;
        };
        
        Callable<Integer> task3 = () -> {
            Thread.sleep(1500);
            return 300;
        };
        
        Future<Integer> future1 = callablePool.submit(task1);
        Future<Integer> future2 = callablePool.submit(task2);
        Future<Integer> future3 = callablePool.submit(task3);
        
        try {
            System.out.println("Task1 result: " + future1.get());
            System.out.println("Task2 result: " + future2.get());
            System.out.println("Task3 result: " + future3.get());
        } catch (InterruptedException | ExecutionException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        callablePool.shutdown();
        
        // ----- 6.2 Future with timeout -----
        ExecutorService timeoutPool = Executors.newSingleThreadExecutor();
        Future<Integer> timeoutFuture = timeoutPool.submit(() -> {
            Thread.sleep(5000);
            return 999;
        });
        
        try {
            Integer result = timeoutFuture.get(2, TimeUnit.SECONDS);
            System.out.println("Result: " + result);
        } catch (TimeoutException e) {
            System.out.println("Task timed out after 2 seconds!");
            timeoutFuture.cancel(true);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        timeoutPool.shutdown();
        
        // ----- 6.3 invokeAll (execute multiple tasks and wait for all) -----
        System.out.println("\n--- invokeAll ---");
        ExecutorService invokePool = Executors.newFixedThreadPool(3);
        
        List<Callable<String>> tasks = Arrays.asList(
            () -> { Thread.sleep(500); return "Task A"; },
            () -> { Thread.sleep(300); return "Task B"; },
            () -> { Thread.sleep(700); return "Task C"; }
        );
        
        try {
            List<Future<String>> futures = invokePool.invokeAll(tasks);
            for (Future<String> f : futures) {
                System.out.println("Result: " + f.get());
            }
        } catch (InterruptedException | ExecutionException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        invokePool.shutdown();
        
        // ----- 6.4 invokeAny (execute tasks, return first completed) -----
        System.out.println("\n--- invokeAny ---");
        ExecutorService anyPool = Executors.newFixedThreadPool(3);
        
        List<Callable<String>> anyTasks = Arrays.asList(
            () -> { Thread.sleep(1000); return "Slow task"; },
            () -> { Thread.sleep(200); return "Fast task"; },
            () -> { Thread.sleep(500); return "Medium task"; }
        );
        
        try {
            String firstResult = anyPool.invokeAny(anyTasks);
            System.out.println("First completed: " + firstResult);
        } catch (InterruptedException | ExecutionException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        anyPool.shutdown();
        
        
        System.out.println("\n========== Part 7: Concurrent Collections ==========\n");
        
        // ----- 7.1 ConcurrentHashMap (thread-safe map) -----
        ConcurrentHashMap<String, Integer> concurrentMap = new ConcurrentHashMap<>();
        
        Runnable mapWriter = () -> {
            for (int i = 0; i < 100; i++) {
                concurrentMap.put(Thread.currentThread().getName() + "-" + i, i);
            }
        };
        
        Thread mw1 = new Thread(mapWriter);
        Thread mw2 = new Thread(mapWriter);
        
        mw1.start();
        mw2.start();
        
        try {
            mw1.join();
            mw2.join();
        } catch (InterruptedException e) {}
        
        System.out.println("ConcurrentHashMap size: " + concurrentMap.size());
        
        // ----- 7.2 CopyOnWriteArrayList (thread-safe list) -----
        CopyOnWriteArrayList<String> cowList = new CopyOnWriteArrayList<>();
        
        cowList.add("A");
        cowList.add("B");
        cowList.add("C");
        
        Runnable listReader = () -> {
            for (String item : cowList) {
                System.out.println("Reader: " + item);
                try { Thread.sleep(10); } catch (InterruptedException e) {}
            }
        };
        
        Runnable listWriter = () -> {
            cowList.add("D");
            cowList.add("E");
            System.out.println("Writer added items");
        };
        
        Thread reader = new Thread(listReader);
        Thread writer = new Thread(listWriter);
        
        reader.start();
        writer.start();
        
        try {
            reader.join();
            writer.join();
        } catch (InterruptedException e) {}
        
        // ----- 7.3 BlockingQueue (producer-consumer) -----
        System.out.println("\n--- BlockingQueue (LinkedBlockingQueue) ---");
        BlockingQueue<Integer> blockingQueue = new LinkedBlockingQueue<>(3);
        
        Thread producerQueue = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                try {
                    blockingQueue.put(i);
                    System.out.println("Queue Producer: added " + i);
                    Thread.sleep(300);
                } catch (InterruptedException e) {}
            }
        });
        
        Thread consumerQueue = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                try {
                    Integer val = blockingQueue.take();
                    System.out.println("Queue Consumer: took " + val);
                    Thread.sleep(500);
                } catch (InterruptedException e) {}
            }
        });
        
        producerQueue.start();
        consumerQueue.start();
        
        try {
            producerQueue.join();
            consumerQueue.join();
        } catch (InterruptedException e) {}
        
        // ----- 7.4 ConcurrentLinkedQueue (non-blocking) -----
        ConcurrentLinkedQueue<String> concurrentQueue = new ConcurrentLinkedQueue<>();
        concurrentQueue.add("First");
        concurrentQueue.add("Second");
        concurrentQueue.add("Third");
        
        System.out.println("\nConcurrentLinkedQueue poll: " + concurrentQueue.poll());
        System.out.println("Queue size: " + concurrentQueue.size());
        
        
        System.out.println("\n========== Part 8: Deadlock Example ==========\n");
        
        System.out.println("--- Deadlock Demonstration ---");
        
        Object resource1 = new Object();
        Object resource2 = new Object();
        
        Thread deadlockThread1 = new Thread(() -> {
            synchronized (resource1) {
                System.out.println("Thread 1: locked resource1");
                try { Thread.sleep(100); } catch (InterruptedException e) {}
                synchronized (resource2) {
                    System.out.println("Thread 1: locked resource2");
                }
            }
        });
        
        Thread deadlockThread2 = new Thread(() -> {
            synchronized (resource2) {
                System.out.println("Thread 2: locked resource2");
                try { Thread.sleep(100); } catch (InterruptedException e) {}
                synchronized (resource1) {
                    System.out.println("Thread 2: locked resource1");
                }
            }
        });
        
        deadlockThread1.start();
        deadlockThread2.start();
        
        System.out.println("Deadlock may occur! (Threads waiting for each other)");
        
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
        
        
        System.out.println("\n========== Part 9: ThreadLocal ==========\n");
        
        ThreadLocal<Integer> threadLocal = ThreadLocal.withInitial(() -> 0);
        
        Runnable threadLocalTask = () -> {
            int value = threadLocal.get();
            value++;
            threadLocal.set(value);
            System.out.println(Thread.currentThread().getName() + " - Value: " + threadLocal.get());
            threadLocal.remove();
        };
        
        Thread tl1 = new Thread(threadLocalTask, "TL-1");
        Thread tl2 = new Thread(threadLocalTask, "TL-2");
        
        tl1.start();
        tl2.start();
        
        try {
            tl1.join();
            tl2.join();
        } catch (InterruptedException e) {}
        
        System.out.println("\n✅ Multithreading file executed successfully!");
    }
}

// ==================== Thread Class Extension ====================

class MyThread extends Thread {
    public MyThread(String name) {
        super(name);
    }
    
    @Override
    public void run() {
        for (int i = 0; i < 3; i++) {
            System.out.println(getName() + ": Count " + i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(getName() + " interrupted");
            }
        }
    }
}

// ==================== Runnable Implementation ====================

class MyRunnable implements Runnable {
    @Override
    public void run() {
        for (int i = 0; i < 3; i++) {
            System.out.println(Thread.currentThread().getName() + ": Count " + i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(Thread.currentThread().getName() + " interrupted");
            }
        }
    }
}

// ==================== Synchronization Classes ====================

class Counter {
    private int value = 0;
    
    public void increment() {
        value++;  // Not atomic!
    }
    
    public int getValue() {
        return value;
    }
}

class SynchronizedCounter {
    private int value = 0;
    
    public synchronized void increment() {
        value++;
    }
    
    public synchronized int getValue() {
        return value;
    }
}

class BankAccount {
    private double balance;
    
    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }
    
    public void deposit(double amount) {
        synchronized (this) {
            balance += amount;
        }
    }
    
    public void withdraw(double amount) {
        synchronized (this) {
            if (balance >= amount) {
                balance -= amount;
            }
        }
    }
    
    public synchronized double getBalance() {
        return balance;
    }
}

class LockCounter {
    private int value = 0;
    private final Lock lock = new ReentrantLock();
    
    public void increment() {
        lock.lock();
        try {
            value++;
        } finally {
            lock.unlock();
        }
    }
    
    public int getValue() {
        lock.lock();
        try {
            return value;
        } finally {
            lock.unlock();
        }
    }
}

class AtomicCounter {
    private AtomicInteger value = new AtomicInteger(0);
    
    public void increment() {
        value.incrementAndGet();
    }
    
    public int getValue() {
        return value.get();
    }
}

// ==================== Additional Classes ====================

class Person {
    private String name;
    private int age;
    
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public String getName() { return name; }
    public int getAge() { return age; }
}

interface Greeting {
    String sayHello(String name);
}

interface Calculator {
    int compute(int a, int b);
}
