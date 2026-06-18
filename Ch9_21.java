import java.util.Scanner ;
public class Ch9_21 {
   public static void main(String[] args) {
    Scanner scan = new Scanner(System.in) ;

    while (true) {
        System.out.println("Enter String");
        String str = scan.nextLine() ;
        String lstr = str.toLowerCase();
        if ( str.isEmpty())
        {
            System.out.println("Stop job !");
            break ;
        }
        else
       
        {
            for (int i = 0 ; i < ( str.length() ) ; )
        {
            
            StringBuffer bstr =  new StringBuffer( lstr) ;     
            bstr.reverse();
         
           
        if (lstr.charAt(i) == bstr.charAt(i))
        {
            System.out.println("Yes palindrome");
            break ;
        }
        else
        {
            System.out.println("No palindrome");
            break ;
        }
        }
        }      
    }
   } 
}
