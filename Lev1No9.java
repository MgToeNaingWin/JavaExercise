import java.util.Scanner;

public class Lev1No9 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter your body weight");
        double bw = scan .nextDouble();
        double cal = bw *19 ;
        System.out.print("Your weight in Calories "+cal);
    }
}