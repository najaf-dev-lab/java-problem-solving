package practice;
import java.util.Scanner;
public class AgeCounter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
       // print message to user to enter their birth year
        System.out.print("Enter your birth year: ");
        int birthYear = input.nextInt();

        // print message to user to enter the current year
        System.out.print("Enter the current year: ");
        int currentYear = input.nextInt(); 

        // Calculate the age
        int age = currentYear - birthYear;

        // Display the age
        System.out.println("You are " + age + " years old.");
        input.close();
    }
}