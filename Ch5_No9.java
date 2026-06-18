import java.util.Scanner;
class Ch5_No9{
    public static void main(String[] args) {
        int power ;
        Scanner scan =new Scanner(System.in);
        System.out.println("Enter power 6,9,12,15,18,21,30,100");
        power = scan.nextInt();
      Checkingpower(power);
    }
  private static void Checkingpower(int p)
    {
       switch (p) 
       {

        case 6:
            System.out.println("Your number is Million");
            break;
        case 9:
            System.out.println("Your number is Billion");
            break;
        case 12:
           System.out.println("Your number is Trillion");
        break;
        case 15:
        System.out.println("Your number is Quadrillion");
        break;
        case 18 :
       System.out.println("Your number is Quintillion");
       break;
       case 21 :
       System.out.println("Your number is Sextillion");
       break;
       case 30 :
       System.out.println("Your number is Nonillion");
       break;
       case 100 :
       System.out.println("Your number is Goolgol");
       break;
       default :
       System.out.println("Please Enter power");
       }
    }
}