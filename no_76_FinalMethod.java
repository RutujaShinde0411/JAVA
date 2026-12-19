class Animal{ 
   final void sound(){
    System.out.println("Animal Makes Sound");
  }
}

class Dog extends Animal{
  
}
public class Main{
  public static void main(String[] args){
    Dog e1= new Dog ();
    
    e1.sound();
  }
}