public class Start {
    public static void main(String[] args) {
        People ob = new People();
        ob.withdraw();
        People2 ob1 = new People2();
        ob1.withdraw();
    }
}

abstract class Atm {
    public abstract void withdraw();
}

class People extends Atm {
    @Override
    public void withdraw() {
        System.out.println("amount withdraw");
    }
}

class People2 extends Atm {
    @Override
    public void withdraw() {
        System.out.println("amount withdraw");
    }
}