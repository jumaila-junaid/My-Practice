public class Constructor {
    public static void main(String[] args) {
        Demo1 object = new Demo1(10, 20);

        Demo1 object2 = new Demo1(object);
        object.display();
        object2.display();
    }

}

class Demo1 {

    int a;
    int b;

    public Demo1(int a, int b) {
        this.a = a;
        this.b = b;
        // System.out.println("hii");
    }

    public Demo1(Demo1 obj) {
        this.a = obj.a;
        this.b = obj.b;
    }

    public void display() {
        System.out.println(a + " " + b);
    }
}
