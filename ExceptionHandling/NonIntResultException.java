package ExceptionHandling ;
public class NonIntResultException extends Exception{
    int a,b ;
    public NonIntResultException(int i, int j)
    {
       a  = i ;
       b = j ; 
    } 
    public String toString()
    {
        return "NonIntResultException[a ="+ a +", b = "+b+"]";
    }
}