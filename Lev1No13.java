import java.util.Scanner;
import java.lang.Math;
public class Lev1No13 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter your invest dollars");
        double p = scan.nextDouble();
        System.out.println("Enter your interest rate compounded");
        double r = scan.nextDouble();
        System.out.println("Enter invest year");
        double n = scan.nextDouble();
        double c = Math.pow(1+r/100,n);
        System.out.println(c);
        double result = p*c;
        System.out.println("The ansewr is"+result);
    }
}
