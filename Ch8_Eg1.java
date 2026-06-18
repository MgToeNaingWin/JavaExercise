public class Ch8_Eg1 {

    public static void main(String[] args) {
        int nums[] =new int [4];
       int numb[] ={3,5,6,7};
        try {
            System.out.println("Gonna generate ");
            nums[7] = 10;
            System.out.println("This won't displayed");
        }catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Array out of bounds!");
        }
    }
}