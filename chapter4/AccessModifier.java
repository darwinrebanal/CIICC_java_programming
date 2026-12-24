package chapter4;

public class AccessModifier {
    public void greetMe(){
        System.out.println("HELLO FORM GREET ME 1");
    };

 private void greetMe3(){
        System.out.println("HELLO FORM GREET ME PRIVATE");
    };
    protected void greetMe2(){
        System.out.println("HELLO FORM GREET ME 2");
    }
    public static void main(String[] args) {
        AccessModifier acc = new AccessModifier();
        acc.greetMe();
        acc.greetMe3();
    }
}

class ClassZ{
    public static void main(String[] args) {
        AccessModifier acc2 = new AccessModifier();
        acc2.greetMe2();
        
    }
}

