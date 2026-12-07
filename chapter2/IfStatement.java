package chapter2;
import java.util.Scanner;

public class IfStatement {
    public static void main(String[] args) {
        int TimeOfTheDay = 8;
        if(TimeOfTheDay > 6)
            System.out.println("Good Moring");
        else
            System.out.println("Good evening");
        System.out.println("rest please");
    }
}
class WhileStatement{
    public static void main(String[] args) {
        byte p = 1;
        while (p < 10){
            System.out.println(p);
            p++;
        } 
    }
}
class DoWhileStatement{
    public static void main(String[] args) {
        int num = 1;

    }
}

class Task1{
    public static void main(String[] args) {
        System.out.println("Enter a month value: ");
        Scanner input = new Scanner(System.in);
        int MonthValue = input.nextInt();
        switch (MonthValue) {
            case 1:
                System.out.println("Days in that month: 31");
                break;
            case 2:
                System.out.println("Days in that month: 28");
                break;
            case 3:
                System.out.println("Days in that month: 31");
                break;
            case 4:
                System.out.println("Days in that month:30 ");
                break;
            case 5:
                System.out.println("Days in that month: 31");
                break;
            case 6:
                System.out.println("Days in that month: 30");
                break;
            case 7:
                System.out.println("Days in that month: 31");
                break;
            case 8:
                System.out.println("Days in that month: 31");
                break;
            case 9:
                System.out.println("Days in that month: 30");
                break;
            case 10:
                System.out.println("Days in that month: 31");
                break;
            case 11:
                System.out.println("Days in that month: 30");
                break;
            case 12:
                System.out.println("Days in that month: 31");
                break;
            default:
                System.out.println("Invalid month number");
                break;
        }

    }
    
}
