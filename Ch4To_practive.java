import java.util.*;
class Student
{
    private String name ;
    private String email;
    public Student ()
    {
        name ="Unknow";
        email ="Unassigned";
    }
    public String getName()
    {
        return name;
    }
    public void setName ( String n)
    {
   this.name = n ;
    }
    public String getEmail()
    {
        return email;
    }
    public void setEmail(String e)
    {
        this.email = e ;
    }
}
class LibaryCard
{
    private Student owner ;
    private int borrowbook;
    public LibaryCard()
    {
        owner = null;
        borrowbook=0;
    }
    public void checkOut(int b)
    {
        borrowbook = borrowbook+b ;
    }
    public int getBoroowbook()
    {
        return borrowbook;
    }
    public void setOwnername(Student o)
    {
    owner = o ;
    }
    
 public Student getOwnername()
 {
    return owner;
 }
public String Display()
{
return "Owner name is "+owner.getName()+"\n"
       +"Owner address is"+owner.getEmail()+"\n"
       +"His number of borrow book is"+borrowbook;
}
}
public class Ch4To_practive {
    public static void main(String[] args) {
        Student student = new Student();
        student.setName("Coli Virco");
        student.setEmail("19otoenaingwin@gmail.com");
        int borrowbook= 19;
        LibaryCard card1 = new LibaryCard();
        card1.setOwnername(student);
        card1.checkOut(borrowbook);
        LibaryCard card2 = new LibaryCard();
        card2.setOwnername(student);
         card1.checkOut(borrowbook);
        System.out.println("Card1 info:");
        System.out.println(card1.Display()+"\n");
        System.out.println("Card2 info:");
        System.out.println(card2.Display()+"\n");
}
}