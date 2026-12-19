class Student{
   public String name="Rutuja";
  
   public void displayname(){
    System.out.println("Student Name=" + name);
  }
}

public class Main{
  public static void main(String[] args){
    Student s1= new Student();
    System.out.println("Student Name:" + s1.name);
    s1.displayname();
  }
}