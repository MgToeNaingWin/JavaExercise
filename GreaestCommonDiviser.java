import java.util.Scanner;

public class GreaestCommonDiviser {

    public static int gcd (int n, int m) {
        int r = n % m ;
        while (r != 0) {
           n = m; 
           m =r ;
           r = n % m ;
        }
        return m;
    }
    public static void main(String[] args) {
       
        Scanner scan  = new Scanner(System.in);
        System.out.println("Enter first number");
        int n = scan.nextInt();
        System.out.println("Enter second number");
        int m = scan.nextInt();
        int gcd = gcd(n, m);
        System.out.println("Gcd of  "+n+"and"+m+" is "+gcd);
    }
}
