package chapter2;
import java.util.Scanner;

public class DaysOfTheMonth {
    int quantity = 3;
    double price = 12.50; 
    public String name = "figures";
    public static void main(String[] args) {
        
        System.out.println("Enter a month value: ");
        Scanner input = new Scanner(System.in);
        int MonthValue = input.nextInt();
        switch (MonthValue) {
            case 1:
                System.out.println("Number of days on January: 31");
                break;
            case 2:
                System.out.println("Number of days on February: 28");
                break;
            case 3:
                System.out.println("Number of days on March: 31");
                break;
            case 4:
                System.out.println("Number of days on April:30 ");
                break;
            case 5:
                System.out.println("Number of days on May: 31");
                break;
            case 6:
                System.out.println("Number of days on June: 30");
                break;
            case 7:
                System.out.println("Number of days on July: 31");
                break;
            case 8:
                System.out.println("Number of days on August: 31");
                break;
            case 9:
                System.out.println("Number of days on September: 30");
                break;
            case 10:
                System.out.println("Number of days on October: 31");
                break;
            case 11:
                System.out.println("Number of days on November: 30");
                break;
            case 12:
                System.out.println("Number of days on December: 31");
                break;
            default:
                System.out.println("Invalid month number");
                break;
        }

    }
    
    
}
