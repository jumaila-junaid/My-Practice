public class Basic {
    public static void main(String[] args) {

        Cat ob = new Cat();
        ob.eat();
        ob.action();
        Dog d = new Dog();
        d.bark();
        d.eat();

    }
}

class Animal {
    int a = 20;

    public Animal() {
        System.out.println("Animal no arg Constructor");
    }

    public void eat() {
        System.out.println("Eating...");
    }
}

class Dog extends Animal {
    int a = 10;

    public Dog() {
        System.out.println("Dog no - arg connstructor");
    }

    public void bark() {
        System.out.println(super.a);
        System.out.println("barking....");
    }
}

class Cat extends Dog {
    public void action() {
        System.out.println("cat is sleep");
    }
}