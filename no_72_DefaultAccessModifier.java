class Student{
  int age=25;
  
   void displayAge(){
    System.out.println("Student Age=" + age);
  }
}

public class Main{
  public static void main(String[] args){
    Student s1= new Student();
    s1.displayAge();
  }
}