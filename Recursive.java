public class Recursive {
    public static void main(String[] args)
   {
        int sum = 44 ;
        int res = 16;
       int r = sum % res ;
        while (r !=0)   
        {
            sum = res ;
            res = r ;
            r =sum % res ;
        }
        System.out.println(res);
    }
}