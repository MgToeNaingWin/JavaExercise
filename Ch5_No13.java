import java.util.Scanner;

public class Ch5_No13 {

    static void calculate(double totalsale,int hr)
    {
    double basewages=0.000,overtime=0.000,
    com = 0.000;
    basewages=hr*7.25;
    if(hr>8)
    {
        overtime =(hr-8)*7.25*1.5;
    }
    if ((totalsale >1.00)&&(totalsale<= 99.99)){
        com =totalsale*0.05;
    }
    if((totalsale >100.00)&&(totalsale <=299.99))
    {
        com = totalsale*0.1;
    }
    
        if(totalsale >=300.00)
    {
        com = totalsale*0.15;
    }
double totalwages = basewages + overtime + com;
 System.out.println("Your wages is"+totalwages);
    }
    public static void main(String[] args) {
        double totalsale;
        int hr;
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter your totalsales");
        totalsale = scan.nextDouble();
        System.out.println("Enter your working time");
        hr = scan.nextInt();
        calculate(totalsale, hr);
    }
}