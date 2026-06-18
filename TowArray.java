public class TowArray {
    public static void main (String args [])
    {
        int  [] [] a = 
        {
            {22,33,44,55,66,77},
            {11,12,32,43,54,31},
            {35,36,65,32,89,65}
         };

         for (int i = 0 ; i <3 ; i ++)
         {
         for (int j = 0 ; j <6 ;j ++)
         {
            System.out.print( a [i] [j] + "   ");
         }
            System.out.println(" ");
         
        }
}
}
