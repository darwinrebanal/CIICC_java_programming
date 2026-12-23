package chapter3;

import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        System.out.println("enter a string: ");
        Scanner input = new Scanner(System.in);
        StringBuilder string = new StringBuilder(input.next());
        if(string.toString().equals(string.reverse().toString())){
            System.out.println("The input string is a palindrome");
        }else{
            System.out.println("The input string is not a palindrome");

        }
    }
}
