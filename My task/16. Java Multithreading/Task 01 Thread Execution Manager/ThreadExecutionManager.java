public class ThreadExecutionManager {
    public static void main(String[] args) throws InterruptedException {
        // One printer shared by all threads
        ThreadDetailsPrinter printer = new ThreadDetailsPrinter();

        WorkerThread thread1 = new WorkerThread("Thread-A", printer);
        WorkerThread thread2 = new WorkerThread("Thread-B", printer);
        WorkerThread thread3 = new WorkerThread("Thread-C", printer);

        // false: thread is created but not started
        System.out.println("Before start - Thread-A alive? " + thread1.isAlive());

        // Starts the threads
        thread1.start();
        thread2.start();
        thread3.start();

        // Waits until the threads finish
        thread1.join();
        thread2.join();
        thread3.join();

        // false: threads have finished
        System.out.println("After join - Thread-A alive? " + thread1.isAlive());
        System.out.println("After join - Thread-B alive? " + thread2.isAlive());
        System.out.println("After join - Thread-C alive? " + thread3.isAlive());
        System.out.println("All threads completed.");
    }
}
