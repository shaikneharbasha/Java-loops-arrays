import java.util.Scanner;
class Main
{
 public static void main(String[]args){
  int l,b;
  double r;
  double area,perimeter,circumference;
   
  Scanner scanner=new Scanner(System.in);
   System.out.println("Enter length of Rectangle");
      l=scanner.nextInt();
    System.out.println("Enter breadth of Rectangle");
      b=scanner.nextInt();
       area=l*b;
      System.out.println(" area of Rectangle"+area);
      perimeter=2*(l+b);
      System.out.println(" perimeter of Rectangle"+perimeter);
       System.out.println("Enter Radius of Circle");
        r=scanner.nextDouble();
          circumference=2*3.14*r;
        System.out.println("circumference of circle"+circumference);

      

   }
}