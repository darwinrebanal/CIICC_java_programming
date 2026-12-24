package chapter4;

public class Task8 {
    public String add(int num1, int num2, int num3, int num4){
        int sum = num1 + num2 + num3 + num4;
        return Integer.toString(sum);
    }
    public static void main(String[] args) {
        int num1 = 3;
        int num2 = 6;
        int num3 = 2;
        int num4 = 21;
        Task8 addition = new Task8();
        String res = addition.add(num1, num2,num3,num4);
        System.out.println(res + " = (" + num1 + " + " + num2 + " + " + num3 + " + " + num4 +")");
    }
}
