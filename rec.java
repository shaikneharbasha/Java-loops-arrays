import java.util.Scanner;
 class Main{
   public static void main(String args[]){
    double l,b;
    double peri,area;
    Scanner sc =new Scanner(System.in);
     System.out.println("Enter length");
     l=sc.nextDouble();
      System.out.println("Enter breadth");
     b=sc.nextDouble();
      peri=2*(l+b);
      area=l*b;
       if(area>peri){
       System.out.println("Area is greater than perimeter");
       }
       else{
       System.out.println("perimeter greater than  area");
       }}}
