public class Poly {
    public static void main(String[] args) {
        Add ob = new Add();
        ob.abc();
        System.out.println(ob.abc("vimal", "vimal"));
        Ab ob1 = new Ab();
        ob1.abc();
    }
}

class Add {

    public void abc() {
        System.out.println("hiii");
    }

    public int abc(int a, int b) {
        return a + b;
    }

    public int abc(int a, int b, int c) {
        return a + b + c;
    }

    public String abc(String a, String b) {
        return a + " " + b;
    }
}

class Ab extends Add {
    public void abc() {
        System.out.println("hello");
    }
}
