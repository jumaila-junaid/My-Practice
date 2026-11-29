public class Example {
    public static void main(String[] args) {
        print ob = new print();
        ob.abc();
        ob.write();
        System.out.println(ob.add(5));
    }
}

interface test {
    default void write() {
        System.out.println("hii");
    }

    public static void print() {

    }

    void abc();

    int add(int a);
}

class print implements test {
    @Override
    public void abc() {
        System.out.println("hiii");
    }

    @Override
    public int add(int a) {
        return a + 10;
    }
}