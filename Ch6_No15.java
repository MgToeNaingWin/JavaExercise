import java.util.Scanner;
public class Ch6_No15 {
    static boolean checkingPerfect(int num){
        boolean stateus = false ;
        int sum = 0;
        System.out.print("Divisior of "+num+" are :" );
        for (int i = 1 ; i <= (num/2); i++)
        {
            if(num %i == 0)
            {
                System.out.print(i);
                sum  +=i ;
            }
            if(num% i== 0 && ( i < num/2 ) )
            {
                System.out.print( "+");
            }
        }
        if (sum==num)
        {
            stateus = true ;
        }
        return stateus ;
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter number to check perfect number");
        int num =scan.nextInt();
        if (checkingPerfect(num)) {
            System.out.println("\n"+num+" is perfect number.");
            System.out.println("\n");
        }
        else{
            System.out.println("\n"+num+" is not perfect number.");
            System.out.println("\n");
        }
        for (int i = 20 ; i<=30 ; i++)
        {
            if (checkingPerfect(i)) {
                System.out.println("\n"+i+" is perfect number.");
                System.out.println("\n");
            }
            else{
                System.out.println("\n"+i+" is not perfect number.");
                System.out.println("\n");
            }
        }
        for (int i = 490 ; i<=500 ; i++)
        {
            if (checkingPerfect(i)) {
                System.out.println("\n"+i+" is perfect number.");
                System.out.println("\n");
            }
            else{
                System.out.println("\n"+i+" is not perfect number.");
                System.out.println("\n");
            }
        }
    }
}
