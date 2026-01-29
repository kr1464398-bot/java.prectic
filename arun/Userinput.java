import java.util.Scanner;
public class Userinput {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int rollnum;
        float salary;
        double pi;
        char gender;
        String address;
        System.out.println("Enter roll number: ");
        rollnum=sc.nextInt();
        System.out.println("Enter salary: ");
        salary=sc.nextFloat();
        System.out.println("Enter pi value: ");
        pi=sc.nextDouble();
        System.out.println("Enter the address: ");
        address=sc.nextLine();
        System.out.println("Enter the gender of an employee: ");
        gender=sc.next().charAt(0);






        System.out.println("Roll number is: " + rollnum);
        System.out.println("Salary is: " + salary);
        System.out.println("Pi value is: " + pi);
        System.out.println("Address is: " + address);
        System.out.println("Gender is: " + gender);
        System.out.print("Enter the address: ");
        
        System.out.println("Enter the gender of an employee: ");
        
    }
    
}


    

