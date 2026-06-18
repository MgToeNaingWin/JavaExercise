import java.util.Scanner;
import java.text.DecimalFormat;

public class DcFormat {

    public static void main(String [] args)
    {
    Scanner scan = new Scanner (System.in);
    System .out.print("Hello,Dear Friends Enter Your name");
    String name = scan.next();
    System .out.println("Oh nice name"+name);
    System .out.print("Hey youh Enter Your age:");
    int age = scan.nextInt();
    System .out.println("Thanks bro Your now"+age);

    System .out.print("Enter your Salary");
    double salary = scan .nextDouble();
     DecimalFormat dcf= new DecimalFormat("0.000");
     System .out.println(salary);
     System .out.println("Your Salary is"+dcf.format(salary));     
    }
}