import java.util.*;

class DiceDemo
{
    private int number;
    private Random ran;
    public DiceDemo()
    {
    number = 0;
    ran = new Random();
        
    }
    public int getNumber()
    {
        return number;
    }
    public void roll ()
    {
        number=ran.nextInt(6)+1;
    }
}
public class Ch4Dice {

    public static void main(String[] args) {
        DiceDemo d1,d2,d3;
        d1 = new DiceDemo();
        d1.roll();
        d2 = new DiceDemo();
        d2.roll();
        d3 = new DiceDemo();
        d3.roll();
        System.out.println("After rolling three Dice:"+"\n"+d1.getNumber()+"\n"
        +d2.getNumber()+"\n"+d3.getNumber());
    }
}