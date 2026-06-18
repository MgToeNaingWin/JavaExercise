import java.util.Scanner;

public class Ch9_10 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        while (true) {
            System.out.println("Enter number to revese");
            String str = scan.nextLine();
        if(str.isEmpty())
        {
            System.out.println("Oh Dear Madon Stop job!");
            break ;
        }
        StringBuffer rst =new StringBuffer (str);
       rst.reverse();
        System.out.println(rst);
        }   
    }
}
