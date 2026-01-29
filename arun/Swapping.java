import java.util.Scanner;
public class Swapping {
    public static void main (String[] args){
        int a;
        int b;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first value: ");
        a=sc.nextInt();
        System.out.println("Enter Secand value: ");
        b=sc.nextInt();
        System.out.println("Orginal Value before swapping: a=>"+a+"b=>"+b);
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("Value after swapping: a=>"+a+"b=>"+b);

    }
}
