import  java.util.*;
import java.util.Scanner;
class Student {

    public static void main (String[] args)
    {
        Scanner scan = new Scanner(System.in) ;
        System .out.print("Enter your Roll");
        int roll =scan.nextInt();
        System .out.println("Nice How about your trainng "+roll);
        System .out.print("PLs Can you tell how you about train for your exam without space?");
        String train = scan.next();
        System .out.println("Ohh yey  "+train);

    }
}