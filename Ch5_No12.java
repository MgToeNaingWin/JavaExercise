import java.util.Scanner;

public class Ch5_No12 {
static void Checkingyear(int year)
{
    if ((year%4==0)&&(year%100==0)||(year%400==0))
    {
        System.out.println(year+"is leap year.");
    }
    else
    {
        System.out.println(year+"is not leap year");
    }
}
public static void main(String[] args) {
    int year;
    Scanner scan=new Scanner(System.in);
    System.out.println("Enter year to check leap year");
    year=scan.nextInt();
    Checkingyear(year);
}
}