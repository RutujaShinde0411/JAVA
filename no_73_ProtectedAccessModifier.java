class Animal{
   protected String name="Dog";
  
   protected void displayname(){
    System.out.println("Name=" + name);
  }
}

class Dog extends Animal{
  
}

public class Main{
  public static void main(String[] args){
    Dog d1= new Dog();
    d1.displayname();
  }
}