import java.util.Scanner;
public class Ch6_No13 {
   
        private static boolean isPrime(int number) {
            if (number < 2) {
                return false;
            }
            for (int i = 2; i <= number /2 ; i++) {
                if (number % i == 0) {
                    return false;
                }
            }
            return true;
        }
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            
            System.out.print("Enter a number: ");
            int num = scanner.nextInt();
            int prime = 0 ;
            for (int i = 2; i <= num; i++) {
                if (isPrime(i)) {
                    prime ++ ;
                }
            }
            System.out.println("Prime number between  2"+ " and " + num +" have "+prime);
        }
    
}                                                                                                                                                                                                               
