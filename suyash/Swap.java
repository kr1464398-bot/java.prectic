import java.util.Scanner;
public class Swap {
    public static void main(String[] args){
        int a,b,c;
        System.out.println("Enter the a :");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        System.out.println("Enter the b :");
        int b=sc.nextInt();
        c=a;
        a=b;
        b=c;
        System.out.println("");
        System.out.println("a="+a);
        System.out.println("b="+b);


    }
    
}
