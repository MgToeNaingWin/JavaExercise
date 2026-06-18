import java.util.Scanner ;
public class Ch9_11 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a =0 ,e = 0 , ic = 0 ,o = 0,u = 0 ;
        while (true) {
            System.out.println("Enter String to count vowel");
            String str = scan.nextLine();
            if(str.isEmpty())
            {
                System.out.println("Ok WEll DONE!");
                break;
            }
        for(int i = 0 ; i <str.length();i++)
        {
           if (str.charAt(i) == 'a')
            {
                a++ ;
            }
            if(str.charAt(i)=='e')
            {
                e++ ;
            }
            if(str.charAt(i)=='i')
            {
                ic++ ;
            }
            if(str.charAt(i)=='o')
            {
                o++ ;
            }
            if(str.charAt(i)=='u')
            {
                u++ ;
            }
        }
          System.out.println("Your String of a:"+a);
          System.out.println("Your String of e:"+e);
          System.out.println("Your String of i:"+ic);
          System.out.println("Your String of o:"+o);
          System.out.println("Your String of u:"+u);
        }
    }
}
