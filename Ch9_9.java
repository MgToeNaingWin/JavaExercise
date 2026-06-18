import java.util.Scanner ;
public class Ch9_9 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        while (true) 
        {
           System.out.println("Enter String");
           String str = scan.nextLine();
           if (str.charAt(0) == '@' )
           {
            System.out.println("Stop Job!");
            break;
           }
           if (str.length() > 1)
           {
               System.out.println("Enter only one Character");
           }
           if (str.length() == 1)
           {
           char ch = str.charAt(0);
           int aci = ch ;
         System.out.println(aci);
        }
       
    }
    }
}