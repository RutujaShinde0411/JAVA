class Employee {
int id;
String name;
static String company= "Persistent";
  }
  
  public class Main{
    public static void main(String[] args) {
         Employee e1 = new Employee ();
         Employee e2 = new Employee ();
         
         e1.id=1;
         e1.name="Rutuja";
         
         e2.id=2;
         e2.name="Arti";
         
         System.out.println("Name=" + e1.name + "\nCompany Name=" + Employee.company);
         System.out.println("Name=" + e2.name + "\nCompany Name=" + Employee.company);
             
      }
  }