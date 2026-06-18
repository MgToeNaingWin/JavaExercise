import java.util.Scanner ;
class Lev1No8 {
public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    System.out.println("Enter your Celsius to Convert Fahrenheit");
    double cel = scan.nextDouble();
    double fer = 1.8  * cel +32 ;
    System.out.print("Answer is \n "+cel+"Cel="+fer+"Fer");
}

}