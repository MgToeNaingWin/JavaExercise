import java.util.*;

class Card {
    private Random rand ;
    private int color , num ;

    public Card ()
    {
        color = 0 ;
        num = 0 ;
        rand  = new Random();
    }

    public int getnum()
    {
        return num ;
    }
    public int getColor ()
    {
        return color ;
    }
    public void Spain ()
    {
        num = rand.nextInt(15-10+1)+10 ;
        color = rand.nextInt(3)+1 ;
    }
}
public class Ch4Color {
    public static void main(String[] args) {
        Card c1 = new Card();
        Card c2 = new Card();
        Card c3 = new Card();
        c1.Spain();
        c2.Spain();
        c3.Spain();
        System.out.println("Winning Card Combination: ");
        System.out.println("1 - red; 2 - green; 3 - blue");
        System.out.println(" Color       Number");
        System.out.println("Answer " + c1.getColor() +"     "+  c1.getnum()+"\n" +
                            "Answer "+ c1.getColor() +"     "+c2.getnum()+"\n"+ 
                            "Answer "+ c3.getColor()+"      "+c3.getnum());
    }
}
