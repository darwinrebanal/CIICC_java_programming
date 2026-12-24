package chapter2;

public class Task2 {
    public static void main(String[] args) {
        String a = new String("Wow");
        String b = a;
        String c = b + "!";
        String d = c;

        boolean b1 = a == b;
        boolean b2 = d.equals(b + "!");
        boolean b3 = !c.equals(a);
        System.out.println(b1);
        System.out.println(b2);
        System.out.println(b3);
        if(b1 && b2 && b2){
            System.out.println("SUCCESS!!");
        };

    }
}
