public class Ch6_No10 {
    public static void main(String[] args) {
        System.out.print("   ");
        for ( int col = 5 ; col <= 25 ; col +=5)
        {
            System.out.format( "%8d" ,col);
        }
        System.out.println(" ");
        for( int col = 11; col <= 20 ; col++)
        {
            System.out.format("%3d", col);
            for(int row = 5 ; row <= 25 ; row +=5 )
            {
                System.out.format("%8d", row *col*19) ;
            }
            System.out.println(" ");
        }
       
    }
}