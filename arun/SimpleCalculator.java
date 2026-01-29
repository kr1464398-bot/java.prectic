// import java.util.*;
import java.util.Scanner;
public class SimpleCalculator {
    public static void main(String[] args) {
        {
        Scanner sc= new Scanner(System.in);
        int num1, num2, result;
        System.out.print("Enter first number: ");
        num1 = sc.nextInt();
        System.out.print("Enter Second number: ");
        num2 = sc.nextInt();
        result = num1 + num2;
        System.out.println("Sum of " + num1 + " and " + num2 + " is: " + result);
        result = num1 - num2;
        System.out.println("Difference of " + num1 + " and " + num2 + " is: " + result);
        result = num1 * num2;
        System.out.println("Multiplication of " + num1 + " and " + num2 + " is: " + result);
        result = num1 / num2;
        System.out.println(" Division or quotient of " + num1 + " and " + num2 + " is: " + result);
        } 
    }
}
