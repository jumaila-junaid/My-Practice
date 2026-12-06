public class NumberPrinter {
    // synchronized: prints one full line at a time, so output is not mixed
    public synchronized void printNumber(String type, int number) {
        System.out.print(type + ": ");
        System.out.println(number);
    }
}
