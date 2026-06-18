import java.util.Scanner;

public class Lev1No7
{
    public static void main(String[] args) {
        System.out.println("Enter your Centimeter to conert feet and  inches");
        Scanner scan = new Scanner(System.in);
        double  cm = scan.nextDouble();
        double feet1 = cm / 2.54 ;
        double feet = feet1 /12;
        double in = feet1 % 12 ;
        System.out.println("Your cm ="+feet+"Foot and"+in+"inches");

    }
}