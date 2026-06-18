import java.util.Scanner;
import java.util.Date;

public class Lev1No11 {

    public static void main(String[] args) {
        Scanner scan = new Scanner (System.in);
        Date today = new Date();
        System.out.println("Enter your born year");
        int year = scan.nextInt();
        int nowyear = today.getYear() + 1900;
        int age = nowyear - year ;
        System.out.print("You were born in "+year+"and you will be"+age+"this year");

    }
}