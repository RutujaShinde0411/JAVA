class Student{
String name;
static String college= "P.V.G.College";

   static void displayCollege(){
     System.out.println("College:" + college);
   }
  }
  
  public class Main{
    public static void main(String[] args) {
         Student s1 = new Student();
         Student s2 = new Student();
         
         s1.name="Rutuja";
         s2.name="Sakshi";
         
         System.out.println("Student Name:"+ s1.name);
         Student.displayCollege();
         
         System.out.println("Student Name:"+ s2.name);
         Student.displayCollege();
      }
  }