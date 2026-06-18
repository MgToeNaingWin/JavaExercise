package ExceptionHandling;

public class Ch8_Eg4 {
    public static void main(String[] args) {
        int num [] = {21,20,24,35,37,45,50,60};
        int numb [] ={ 2,0,4,0,3};
        for  (int i =0 ; i<num.length ; i++)
        {
            try{
                if ( num[i] % numb[i] != 0)              
                    throw  new NonIntResultException(num[i],numb[i]);
                    System.out.println("num[i]" + "/" + "numb[i]"+"="+( num[i] / numb [i]));
                }
               catch (ArithmeticException exe)
            {
                System.out.println("Can't not divisible");
           }
           catch (ArrayIndexOutOfBoundsException e)
          {
            System.out.println("No founding element");
          }
          catch(NonIntResultException exe)
          {
             System.out.println(exe);
          }
        }
    }
}
