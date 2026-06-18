import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
public class Ch10_No18 {
    public static void main(String[] args) {
        Scanner scan= new Scanner(System.in);
        ArrayList<String> flist = new ArrayList<String>();
        for (int i = 0 ; i<10 ;i++)
        {
            System.out.println("Enter fortune message :");
            flist.add(scan.nextLine());
        }
      
        Random ran = new Random();
        while (true) {
            System.out.println("Press yes to check your fortune \n(OR)\nPress No to Stop Job");
            String you = scan.next();
            if (you.equalsIgnoreCase("yes")) {
                System.out.println(flist.get(ran.nextInt(10)));
            }
            else
            {
                System.out.println("Stop Job!");
                break;
            }
        }
    }
}
