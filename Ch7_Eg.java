import java.util.*;
class Method {

    String name ;
    int point;

    public Method ( String strname ,int p)
    {
        this.name =strname;
        this.point=p;
    }
    public Method(String sname)
    {
        this.name = sname ;
        this.point=190;
    }
    void addpoint (int p)
    {
        this.point += p;
    }
    void purches( int p)

    {
        this.point -=p ;
    }
    int grtPoint()
    {
        return point ;
    }
}
/**
 * Ch7_Eg
 */
public class Ch7_Eg {

    public static void main(String[] args) {
        Method card = new Method("Mg Mg Lwin");
        Method scard = new Method("Aung Thu",120);
        scard.addpoint(150);
        scard.purches(100);
        System.out.println("Mg Mg Lwin point"+card);
        System.out.println("Aung Thu point remain"+scard.grtPoint());
    }
}