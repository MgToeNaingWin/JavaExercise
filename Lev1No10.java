import java.util.Scanner;

public class Lev1No10 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter your Fahrenheit to Convert Celsius");
        Double Fah = scan.nextDouble();
        Double  Cel = (Fah- 32)*5/9;
        System.out.print("Answer is \n "+Fah+"Cel="+Cel+"Fer");
    }
}