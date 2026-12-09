class Rectangle {
int length;
int width;

      Rectangle (int length, int width){
        this.length=length;
        this.width=width;
        }
        
        public int calculateArea(){
          int area = this.length*this.width;
          return area;
        }
  }
  
  public class Main{
    public static void main(String[] args) {
        Rectangle e1 = new Rectangle(10,5);
        System.out.println("Area of 1= " + e1.calculateArea());
       
        Rectangle e2= new Rectangle(8,4);
        System.out.println("Area of 2= " + e2.calculateArea());       
      }
  }