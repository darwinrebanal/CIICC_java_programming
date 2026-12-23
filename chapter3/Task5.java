package chapter3;
import java.util.Arrays;
import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        System.out.println("Enter 3 integer: ");
        Scanner input1 = new Scanner(System.in);
        Scanner input2 = new Scanner(System.in);
        Scanner input3 = new Scanner(System.in);
        // Scanner input = new Scanner(System.in);
        int[] inputs = {input1.nextInt(), input2.nextInt(), input3.nextInt()};
        Arrays.sort(inputs);
        if(inputs[0] == inputs[1] && inputs[1] == inputs[2]){
            System.out.println("All numbers are equal");
        } else{
            System.out.println("largest number: " + inputs[2]);
        }
    }
}
