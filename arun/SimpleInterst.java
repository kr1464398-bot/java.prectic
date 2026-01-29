import java.util.Scanner;
public class SimpleInterst {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        float P,R,T,Result;
        System.out.println("Enter the P value: ");
        P=sc.nextFloat();
        System.out.println("Enter the R value: ");
        R=sc.nextFloat();
        System.out.println("Enter the T value: ");
        T=sc.nextFloat();
        Result=P*R*T/100;
        System.out.println("SimpleInterst is"+Result);
    }
    
}
