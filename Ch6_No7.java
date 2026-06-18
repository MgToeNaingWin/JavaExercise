import java.util.Scanner;

public class Ch6_No7 {
    static boolean checkingPrime(int num)
    {
        boolean stateus = false ;
        for (int i=2 ; i <= (num /2) ; i++)
        {
            if (num % i == 0)
            {
                stateus = false ;
                break ;
            }
            else
            {
                stateus = true ;
            }
        }
        return stateus ;
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num ;
        do {
            System.out.println("Enter negative number to Stop !");
            System.out.println("Enter number to check prime number");
             num = scan.nextInt();
            if(num < 0)
            {
                System.out.println("Stop Current job");
                break;
            }
            else {
                if (num > 1)
                {
                    boolean stateus = checkingPrime(num) ;
                    if (stateus == true) {
                        System.out.println(num +" is prime number.");
                    }
                    else
                    {
                        System.out.println(num +" is not prime number.");
                    }
                }
            }
        } while (num > 0) ;
    }
}
