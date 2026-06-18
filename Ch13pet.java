import java.util.ArrayList; 
 import java.util.Scanner; 
 
 public class Ch13pet { 
 public static void main(String[] args) { 
  Scanner sc=new Scanner(System.in); 
  String name,type; 
  ArrayList<Object> pets=new ArrayList<Object>(); 
  while(true) { 
   System.out.println("Pass Enter to continue or Pass stop to stop!"); 
   
   String ck = sc.nextLine();

   if (ck.equalsIgnoreCase("Stop"))
    {
  break;
}

else
{

    System.out.println("Enter name");
    name=sc.nextLine();
  
     System.out.println("Enter pets type(dog/cat):"); 
     type=sc.nextLine(); 
     if(type.equals("dog"))  
      pets.add(new Dog(name,"d")); 
     else 
      pets.add(new Cat(name,"c")); 
  }
 
  }//end while 
  for(Object obj:pets) { 
   if(obj instanceof Dog) 
    System.out.println(((Dog)obj).getName()+"\t"+((Dog)obj).getType()); 
   else 
    System.out.println(((Cat)obj).getName()+"\t"+((Cat)obj).getType());
} 
 
}//end main 
}//end class
 class Cat { 
    private String name,type; 
    Cat(String n,String t){ 
     this.name=n; 
     this.type=t; 
    } 
    
    public String getName() { 
     return name; 
    } 
    
    public void setName(String name) { 
     this.name = name; 
    } 
    
    public String getType() { 
     return type; 
    } 
    
    public void setType(String type) { 
     this.type = type; 
    }} 
    
  class Dog { 
    private String name,type; 
    Dog(String n, String t) 
    { 
     this.name=n; 
     this.type=t; } 
    
    public String getName() { 
     return name; 
    } 
    
    public void setName(String name) { 
     this.name = name; } 
    public String getType() { 
     return type; 
    } 
    
    public void setType(String type) {
        this.type = type; 
} 
} 