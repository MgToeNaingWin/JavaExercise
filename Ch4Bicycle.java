import java.util.*;
class Account
{
    private String owner ;
    private double balance;
   public Account()
    {
        owner="Unsigned";
        balance=0.0;
    }
    public void Setowner(String n)
    {
        this.owner= n ;
    }
    public String GetOwner()
    {
        return owner ;
    }
    public void bill (double b)
    {
        this.balance= b ;
    }
    public Double GetBalance ()
    {
        return balance ;
    }
    public void billadd (double atm)
    {
        balance += atm ;
    }
    public void  billdept (double dtm)
    {
        balance -= dtm ;
    }

}

public class Ch4Bicycle {
    
        public static void main(String[] args) {
            Account acc = new Account();
            acc.Setowner("Mg Toe Naing Win");
            acc.bill(500);
            acc.billadd(120);
            acc.billdept(600);
            System.out.println("Owner name is "+acc.GetOwner() +"\n"+ "Balance is " + acc.GetBalance());

        }
}
