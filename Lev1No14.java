import java.util.Scanner;
import java.lang.Math;
public class Lev1No14 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter radius");
        double r = scan.nextDouble();
        double V =  4/3*3.142*(Math.pow(r, 3));
        System.out.println("Volume is "+V);

    }
}
