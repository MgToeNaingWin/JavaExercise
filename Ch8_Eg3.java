public class Ch8_Eg3 {
    public static void main(String[] args) {
        int nume[] = {22,33,44,66,77};
        int numb[] ={2 , 0 ,12 ,0,5};
        for(int i = 0 ;i<nume.length ; i++)
        {
            try {
                System.out.println(nume[i]+"/"+ numb[i]+"="+(nume[i]/numb[i]));
            }catch (ArithmeticException e )
            {
                System.out.println("Can't divisible by zero");
            }
        }
    }
}
