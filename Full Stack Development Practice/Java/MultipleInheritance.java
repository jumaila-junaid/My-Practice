public class MultipleInheritance {
    public static void main(String[] args) {

        Child ob = new Child();

        ob.showA();
        ob.showB();
        ob.showC();
        ob.showChild();

        System.out.println("Name: " + ob.name);
        System.out.println("Sum: " + ob.add(10, 20));
    }
}

class A {
    String name = "Vimal";

    public void showA() {
        System.out.println("Class A method");
    }
}

interface B {
    void showB();
}

interface C {
    void showC();

    int add(int x, int y);
}

class Child extends A implements B, C {

    @Override
    public void showB() {
        System.out.println("Interface B method");
    }

    @Override
    public void showC() {
        System.out.println("Interface C method");
    }

    @Override
    public int add(int x, int y) {
        return x + y;
    }

    public void showChild() {
        System.out.println("Child class own method");
    }
}