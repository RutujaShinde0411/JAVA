class Employee {
   final int salary=25000;
  
   public void displaySalary (){
    System.out.println("Salary is=" + salary);
  }
  
  //salary=30000; can not reassign 
}

public class Main{
  public static void main(String[] args){
    Employee e1= new Employee ();
    
    e1.displaySalary();
  }
}