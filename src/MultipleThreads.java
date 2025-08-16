import javafx.beans.binding.IntegerBinding;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

// TODO - https://www.journaldev.com/1162/java-multithreading-concurrency-interview-questions-answers
public class MultipleThreads extends Thread {

    public void run() {
        try {
            Thread.sleep(100);
            System.out.println("Thread invoked");
        } catch (InterruptedException e) {
            throw new RuntimeException("" + e);
        }
    }

    public static void main(String[] args) {
        Thread t1 = new MultipleThreads();
        // In case implements Runnable interface
        // Thread thread = new Thread(t1);
        // thread.start();

        t1.start();

        try {
            t1.join();
        } catch (InterruptedException e) {
            System.out.println("");
        }
        System.out.println("Before interrupt");
        t1.interrupt();
        // Interrupted thread cannot be invoked again
        //t1.start();

        MultipleThreads t2 = new MultipleThreads();
        t2.start();
        try {
            t2.join();
        }catch (InterruptedException e){

        }

        // TODO -- Join will block current running thread and let the joining thread to complete its task
        // In this case main Thread is blocked until thread it joins (t1 and t2) completes its tasks

        System.out.println("Thread finished");
    }
}

class ThreadPool implements Runnable {

    private String message;
    public ThreadPool(String s){
        this.message=s;
    }
    public void run() {
        System.out.println(Thread.currentThread().getName()+" (Start) message = "+message);
        processmessage();//call processmessage method that sleeps the thread for 2 seconds
        System.out.println(Thread.currentThread().getName()+" (End)");//prints thread name
    }
    private void processmessage() {
        try {  Thread.sleep(2000);  } catch (InterruptedException e) { e.printStackTrace(); }
    }
}

// TODO To ensure that a thread runs after another?
// final Thread t1 = new Thread(new T1()); // assume T1 is a Runnable
//t1.start();
//t1.join();
//final Thread t2 = new Thread(new T2());
//t2.start();
//t2.join();
//final Thread t3 = new Thread(new T3());
//t3.start();
//t3.join();

class CallableThreadPool implements Callable {

    @Override
    public Object call() throws Exception {
        processmessage();
        return "Hi";
    }

    private void processmessage() {
        try {  Thread.sleep(2000);  } catch (InterruptedException e) { e.printStackTrace(); }
    }
}

class TestThreadPool {
    public static void main(String[] args) {
        // newFixedThreadPool(int)           Creates a fixed size thread pool.
        // newCachedThreadPool()             Creates a thread pool that creates new
        //                                   threads as needed, but will reuse previously
        //                                   constructed threads when they are available (unused in 60 seconds will be terminated)
        // newSingleThreadExecutor()         Creates a single thread.
        ExecutorService executor = Executors.newFixedThreadPool(5);//creating a pool of 5 threads
        for (int i = 0; i < 10; i++) {
            Runnable worker = new ThreadPool("" + i);
            executor.execute(worker);//calling execute method of ExecutorService

            Callable callable = new CallableThreadPool();
            try {
                Future future = executor.submit(callable);
                Object o = future.get();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        executor.shutdown();
        while (!executor.isTerminated()) {   }

        System.out.println("Finished all threads");
    }
}

// TODO Happens Before relationship --> https://www.logicbig.com/tutorials/core-java-tutorial/java-multi-threading/happens-before.html

class OddEven {

    static int N;

    static int counter = 1;

    public void printOddNumber() {

        synchronized (this) {

            while (counter < N) {

                if (counter % 2 == 0) {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }

                // This condition introduced because on the last capitalCount
                // there is chance that it gets printed
                if (counter < N ) {
                    System.out.println(counter + " odd ");

                    counter++;

                    notify();
                }
            }
        }
    }

    public void printEvenNumber() {

        synchronized (this) {

            while (counter < N) {

                if (counter % 2 == 1) {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }

                // This condition introduced because on the last capitalCount
                // there is chance that it gets printed
                if (counter < N) {
                    System.out.println(counter + " even");

                    counter++;

                    notify();
                }
            }
        }
    }

    public static void main(String[] args) {

        OddEven oddEven = new OddEven();

        N = 10;

        Thread t1 = new Thread(() ->
                oddEven.printOddNumber()
        );


        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {
                oddEven.printEvenNumber();
            }
        });

        t1.start();
        t2.start();
    }

}

// print AaBbCcDdEeFf using 2 threads
class StringPattern {

    static int N;
    List<Character> capitalsList = new ArrayList<>();
    List<Character> smallerList = new ArrayList<>();
    char current = 'A';

    int capital = 65;
    int smaller = 97;

    int capitalCount = 0;
    int smallerCount = 0;

    private void populateCapitals() {
        for (int i = 0; i < N; i++) {
            capitalsList.add((char) capital);
            capital++;
        }
    }

    private void populateSmaller() {
        for (int i = 0; i < N ; i++) {
            smallerList.add((char) smaller);
            smaller++;
        }
    }

    private void printCapitals() {
        synchronized (this) {

            while (capitalCount < N) {
                current = capitalsList.get(capitalCount);
                System.out.print(current);
                capitalCount++;
                notify();

                try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            notifyAll();
        }
    }

    private void printSmaller() {
        synchronized (this) {

            while (smallerCount < N) {
                current = smallerList.get(smallerCount);
                System.out.print(current);
                smallerCount++;
                notify();

                try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args) {

        StringPattern stringPattern = new StringPattern();

        N = 6;

        stringPattern.populateCapitals();
        stringPattern.populateSmaller();

        Thread t1 = new Thread(() -> stringPattern.printCapitals());
        Thread t2 = new Thread(() -> stringPattern.printSmaller());

        t1.start();
        t2.start();
    }
}

class PrintNumbers {

    int counter;
    int N;

    private void firstThread() {
        synchronized (this) {

            while (counter < N) {
                System.out.print(counter + " ");
                counter++;

                notify();

                try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            notifyAll();
        }
    }

    private void secondThread() {
        synchronized (this) {

            while (counter < N) {
                System.out.print(counter + " ");
                counter++;

                notify();

                try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args) {

        PrintNumbers printNumbers = new PrintNumbers();
        printNumbers.N = 100;

        Thread t1 = new Thread(() -> printNumbers.firstThread());
        Thread t2 = new Thread(() -> printNumbers.secondThread());

        t1.start();
        t2.start();
    }

}


//TODO Whenever a thread calls java.lang.Thread.yield method, it gives hint to the thread scheduler that it is ready to pause its execution.
// MyThread extending Thread
class MyThread extends Thread
{
    public void run()
    {
        for (int i=0; i<5 ; i++)
            System.out.println(Thread.currentThread().getName()
                    + " in control");
    }
}

// Driver Class
class YieldDemo
{
    public static void main(String[]args)
    {
        MyThread t = new MyThread();
        t.start();

        for (int i=0; i<5; i++)
        {
            // Control passes to child thread
            Thread.yield();

            // After execution of child Thread
            // main thread takes over
            System.out.println(Thread.currentThread().getName()
                    + " in control");
        }
    }
}

// TODO  If join() is called on a Thread instance, the currently running thread will block until the Thread instance has finished executing.
class JoinDemo implements Runnable
{
    public void run()
    {
        Thread t = Thread.currentThread();
        System.out.println("Current thread: "
                + t.getName());

        // checks if current thread is alive
        System.out.println("Is Alive? "
                + t.isAlive());

        for (int i = 0 ; i < 10; i++) {
            System.out.print(i + " ");
        }
    }

    public static void main(String args[]) throws Exception
    {
        Thread t = new Thread(new JoinDemo());
        t.start();

        // Waits for 1000ms this thread to die.
        t.join(1000);

        System.out.println("\nJoining after 1000"+
                " mili seconds: \n");
        System.out.println("Current thread: " +
                Thread.currentThread().getName());


        // Checks if this thread is alive
        System.out.println("Is alive? " + t.isAlive());

        AtomicReference<Map<String, Integer>> atomicReference = new AtomicReference<>();
        Map <String, Integer> map = new HashMap<>();
        map.put("S", 19);
        atomicReference.set(map);

        Map<String, Integer> a = atomicReference.get();
    }
}

// TODO Synchronized vs Atomic vs Volatile https://www.geeksforgeeks.org/difference-between-atomic-volatile-and-synchronized-in-java/

// Volatile only ensures that the access is atomically, while Atomics ensure that the operation is atomically.

// TODO The Java ThreadLocal class enables you to create variables that can only be read and written by the same thread.
// TODO Thus, even if two threads are executing the same code, and the code has a reference to the same ThreadLocal variable,
// TODO the two threads cannot see each other's ThreadLocal variables.
class ThreadLocalExample {

    public static void main(String[] args) throws InterruptedException {
        MyRunnable sharedRunnableInstance = new MyRunnable();

        Thread thread1 = new Thread(sharedRunnableInstance);
        Thread thread2 = new Thread(sharedRunnableInstance);

        thread1.start();
        thread2.start();

        thread1.join(); //wait for thread 1 to terminate
        thread2.join(); //wait for thread 2 to terminate
    }

}

class MyRunnable implements Runnable {

    private ThreadLocal<Integer> threadLocal = new ThreadLocal<>();
    private ThreadLocal<Map<Integer, Integer>> tl = ThreadLocal.withInitial(() -> {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(1, 100);
        return map;
    });

    @Override
    public void run() {
        threadLocal.set( (int) (Math.random() * 100D) );
        System.out.println(tl.get());
        tl.set(new HashMap<>());

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
        }

        System.out.println("Here " + threadLocal.get());
    }
}

// TODO To run threads sequentially --> https://www.fatalerrors.org/a/how-to-ensure-the-sequential-execution-of-threads.html
// WITHOUT using wait and notify
class PrintNumbers1 {
    final static int MAX_NUMBERS = 10;
    public static void main(String[] args) {
        // shared object
        PrintNumbers1 obj = new PrintNumbers1();
        // Creating 3 threads
        Thread t1 = new Thread(new NumberRunnable(obj, 0), "T1");
        Thread t2 = new Thread(new NumberRunnable(obj, 1), "T2");
        Thread t3 = new Thread(new NumberRunnable(obj, 2), "T3");
        t1.start();
        t2.start();
        t3.start();
    }
}

class NumberRunnable implements Runnable{
    PrintNumbers1 obj;
    int threadNumber;
    static int number = 0;
    NumberRunnable(PrintNumbers1 obj, int result){
        this.obj = obj;
        this.threadNumber = result;
    }
    @Override
    public void run() {
        System.out.println("Beforeee " + threadNumber);
        while (number < PrintNumbers1.MAX_NUMBERS) {
            synchronized(obj) {
                // check again for (number < PrintNumbers.MAX_NUMBERS) otherwise one more number my be
                // printed by another thread
                System.out.println("BEfore exec " + threadNumber);
                if(number % 3 == threadNumber && number < PrintNumbers1.MAX_NUMBERS){
                    System.out.println(Thread.currentThread().getName() + " - " + ++number);
                }
                System.out.println("After exec " + threadNumber);
            }
        }
    }
}

// Using wait and notify
class PrintNumbers2 {
    final static int MAX_NUMBERS = 10;
    public static void main(String[] args) {
        // shared object
        PrintNumbers2 obj = new PrintNumbers2();
        // Creating 3 threads
        Thread t1 = new Thread(new NumberRunnable1(obj, 0), "T1");
        Thread t2 = new Thread(new NumberRunnable1(obj, 1), "T2");
        Thread t3 = new Thread(new NumberRunnable1(obj, 2), "T3");
        t1.start();
        t2.start();
        t3.start();
    }
}

class NumberRunnable1 implements Runnable{
    PrintNumbers2 obj;
    int threadNumber;
    static int number = 0;
    NumberRunnable1(PrintNumbers2 obj, int result){
        this.obj = obj;
        this.threadNumber = result;
    }
    @Override
    public void run() {
        System.out.println("Beforeee " + threadNumber);
        synchronized (obj) {
            while (number < PrintNumbers2.MAX_NUMBERS - 2) {
                while (number % 3 != threadNumber) {
                    try {
                        obj.wait();
                    } catch (InterruptedException e) {
                        // TODO Auto-generated catch block
                        e.printStackTrace();
                    }
                }
                System.out.println(Thread.currentThread().getName() + " - " + ++number);
                obj.notifyAll();
            }
        }
    }
}

class Resource {

    public void doSomething(){
        //do some operation, DB read, write etc
    }

    public void doLogging(){
        //logging, no need for thread safety
    }
}

// TODO Using Conurrent Locks (Rentrant locks)
// Java Lock API provides more visibility and options for locking, unlike synchronized where a thread might end up waiting indefinitely for the lock, we can use tryLock() to make sure thread waits for specific time only.
// Synchronization code is much cleaner and easy to maintain whereas with Lock we are forced to have try-finally block to make sure Lock is released even if some exception is thrown between lock() and unlock() method calls.
// synchronization blocks or methods can cover only one method whereas we can acquire the lock in one method and release it in another method with Lock API.
// synchronized keyword doesn’t provide fairness whereas we can set fairness to true while creating ReentrantLock object so that longest waiting thread gets the lock first.
// We can create different conditions for Lock and different thread can await() for different conditions.

// it’s possible to make them fair (longest waiting thread to get priority for execution)
// it’s possible to make a thread responsive to interruption while waiting on a Lock object.
// it’s possible to try to acquire the lock, but return immediately or after a timeout if the lock can’t be acquired
// it’s possible to acquire and release locks in different scopes, and in different orders
class ConcurrencyLockExample implements Runnable {

    private Resource resource;
    private Lock lock;

    public ConcurrencyLockExample(Resource r) {
        this.resource = r;
        this.lock = new ReentrantLock();
    }

    @Override
    public void run() {
        try {
            if (lock.tryLock(10, TimeUnit.SECONDS)) {
                resource.doSomething();
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            //release lock
            lock.unlock();
        }
        resource.doLogging();
    }
}


// TODO Producer Consumer problem solved
// The Producer-Consumer problem is a classical multi-process synchronization problem,
// that is we are trying to achieve synchronization between more than one process.
//
// There is one Producer in the producer-consumer problem, Producer is producing some items,
// whereas there is one Consumer that is consuming the items produced by the Producer.
// The same memory buffer is shared by both producers and consumers which is of fixed-size.
//
// The task of the Producer is to produce the item, put it into the memory buffer, and
// again start producing items. Whereas the task of the Consumer is to consume the item from the memory buffer.

// java.util.concurrent.BlockingQueue is a Queue that supports operations that wait for the queue to become non-empty when
// retrieving and removing an element, and wait for space to become available in the queue when adding an element.
class ProducerConsumerTest {
    public static void main(String[] args) {
        CubbyHole c = new CubbyHole();
        Producer p1 = new Producer(c, 1);
        Consumer c1 = new Consumer(c, 1);
        p1.start();
        c1.start();
    }
}
class CubbyHole {
    private int contents;
    private boolean available = false;

    public synchronized int get() {
        while (!available) {
            try {
                wait();
            } catch (InterruptedException e) {}
        }
        available = false;
        notifyAll();
        return contents;
    }
    public synchronized void put(int value) {
        while (available) {
            try {
                wait();
            } catch (InterruptedException e) { }
        }
        contents = value;
        available = true;
        notifyAll();
    }
}
class Consumer extends Thread {
    private CubbyHole cubbyhole;
    private int number;

    public Consumer(CubbyHole c, int number) {
        cubbyhole = c;
        this.number = number;
    }
    public void run() {
        int value = 0;
        for (int i = 0; i < 10; i++) {
            value = cubbyhole.get();
            System.out.println("Consumer #" + this.number + " got: " + value);
        }
    }
}
class Producer extends Thread {
    private CubbyHole cubbyhole;
    private int number;

    public Producer(CubbyHole c, int number) {
        cubbyhole = c;
        this.number = number;
    }
    public void run() {
        for (int i = 0; i < 10; i++) {
            cubbyhole.put(i);
            System.out.println("Producer #" + this.number + " put: " + i);
            try {
                sleep((int)(Math.random() * 100));
            } catch (InterruptedException e) { }
        }
    }
}
