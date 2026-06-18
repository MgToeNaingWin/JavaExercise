import java.util.Scanner ;
public class Ch9_20 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in) ;
        while (true)
    {
        System.out.println("Enter string");
       String str = scan.nextLine();
       if (str.isEmpty())
       {
        System.out.println("Stop job!");
        break ;
       }
       else
       {
        StringBuffer bstr = new StringBuffer() ;
        for ( int i =0 ; i < str.length() ; i++)
        {
            char ch = str.charAt(i) ;
            if (ch !=' ')
            {
                bstr.append(ch);
            }
            else
            {
                System.out.println(bstr.reverse());
            }
        }
       }
    } 
    }
   
}
