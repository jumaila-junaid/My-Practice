public class Abc {

    public static void main(String[] args) {
        // String s = new String ("hello");
        // String s1 = new String ("hello");

        // StringBuffer s = new StringBuffer("hello");

        // System.out.println(s.equals(s1));
        // s = s.concat("world");

        // s.append(" world");

        // System.out.println(s);
        Abc object = new Abc();
        System.out.println(object.add("nimal "));

        String s = "hello";

        System.out.println(s.toUpperCase());
        System.out.println(s.charAt(0));
        System.out.println(s.replaceAll(s, "world"));
        s = s.concat(s);

        for (int i = 0; i < s.length(); i++) {
            char[] ch = s.toCharArray();
            System.out.println(ch[i]);
        }

    }

    public String add(String name) {
        return name + "welcome";
    }
}