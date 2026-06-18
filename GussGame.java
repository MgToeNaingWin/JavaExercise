import java.util.*;
import java.util.Scanner;
public class GussGame {

    public static void main(String[] args) {
        int GussNo,RadonNo, allowattemp = 6 , attemp = 0 ;
        Scanner scan = new Scanner(System.in);
        Random rand = new Random();
        boolean state = false ;
        RadonNo = rand.nextInt(100)+1;
        System.out.println("WELCOME From Our Guess Game");
        System.out.println("Try to guess number between 1 to 100");
        while (attemp < allowattemp && state == false ) {
            System.out.println("Enter guess number try to guess");
            GussNo = scan.nextInt();
            attemp++;
            if(GussNo==RadonNo)
            {
            System.out.println("Congartulation!! You are correct at  "+attemp+"atttemps");
            state = true ;
            }
            else{
              System.out.println("Incorrect number!!"+"you left only "+(allowattemp-attemp));
            }
        }
            if(state==false)
            {
                System.out.println("Sorry you have run out attemp"+"The correct number is"+RadonNo);
            }
        

    }
}