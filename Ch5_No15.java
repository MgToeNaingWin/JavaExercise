import java.util.*;
import java.lang.Math;
class Triangle
{
    static final int INVALID_DIMENSION = -1;
    private int a,b,c;
    public Triangle (int a,int b, int c)
    {
     this.a=a;
     this.b=b;
     this.c=c;
    }
    boolean isValid ()
    {
        boolean  checking = (a+b>c) && (b+c>a) && (a+c>b) && a>0 && b>0 && c>0 ;
        return checking;
    }
    int getArea()
    {
        int result = INVALID_DIMENSION ;
        if( isValid() )
        {
            int s = (a+b+c)/2 ;
            result = (int) Math.sqrt(s*(s-a)*(s-b)*(s-c));
        }
        return result ;
    }
    int getPerimeter ( )
    {
        int perimerter = INVALID_DIMENSION ;
        if ( isValid() )
        {
            perimerter = a + b + c ;
        }
        return perimerter ;
    }
 
    public static void main(String[] args) {
        Triangle tt = new Triangle( 3, 5,4) ;
        System.out.println("Area is" + tt.getArea());
        System.out.println("Perimeter is" + tt.getPerimeter());
    }
}