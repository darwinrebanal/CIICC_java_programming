package chapter4;
import java.util.Scanner;

public class Task7 {
    public void addition(int input1, int input2){
        int output = input1 + input2;
        System.out.println("SUM: " + output);
    }
    public void subtraction(int input1, int input2){
        int output = input1 - input2;
        System.out.println("DIFFERENCE: " + output);
    }
    public void division(int input1, int input2){
        int output = input1 / input2;
        System.out.println("QUOTIENT: " + output);
    }
    public void multiplication(int input1, int input2){
        int output = input1 * input2;
        System.out.println("PRODUCT: " + output);
    }

    public static void main(String[] args) {
        System.out.println("ENTER 2 NUMBERS:");
        Scanner a = new Scanner(System.in);
        Scanner b = new Scanner(System.in);
        int input1 = a.nextInt();
        int input2 = b.nextInt();
        Task7 arithmeticOp = new Task7();
        arithmeticOp.addition(input1, input2);
        arithmeticOp.subtraction(input1, input2);
        arithmeticOp.division(input1, input2);
        arithmeticOp.multiplication(input1, input2);
        
    }
    
}
