class Calculator{
   static void addition(int a, int b){
     int sum = a+b;
     System.out.println("Sum of 2 Numbers is " + sum);
   }
  }
  
  public class Main{
    public static void main(String[] args) {
         Calculator.addition(90, 60);
      }
  }