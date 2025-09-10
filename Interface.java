interface Father//blueprint of class not class
{
  void eat(); 
}


interface Mother
{
  void Pet();
}

class Dog implements Father,Mother//with the help of interface
{
  public void eat()
   {
   System.out.println("father eat ");
   }
  
public void Pet()
{
  System.out.println(" play");
 }
}


public class Interface
{
  public static void main(String[] args)
  {
    Dog d=new Dog();
    d.eat();
    d.Pet();
  }
}