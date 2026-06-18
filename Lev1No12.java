import java.util.Scanner;
import java.lang.Math;
public class Lev1No12 {
public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    System.out.println("Enter your weight ");
    int w= scan.nextInt();
    System.out.println("Enter your Height");
    int h = scan.nextInt();
    double bmi = w/Math.pow((h/100.0),2);
System.out.println("Your body mass index is"+ bmi);
}
}