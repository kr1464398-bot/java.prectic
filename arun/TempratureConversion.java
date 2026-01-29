import java.util.Scanner;
public class TempratureConversion {
    public static void main (String[] args){
        float tf,tc;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of tf :");
        tf=sc.nextFloat();
        tf=(tf*9.0f/5.0f)+32;
        System.out.println("Entered value of tf is : "+tf);
        tc=sc.nextFloat();
        System.out.println("Enter the Value of tc: ");
        tc=((tc-32)*(5.0f/9.0f));
        System.out.println("Entered value of tc is : "+tc);
    }

    
}










/*f=c*(9/5)+32;
c=(f-32)*(5/9);*/

