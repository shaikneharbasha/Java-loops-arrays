import java.util.Scanner;
class Main
{
 public static void main(String[]args){
   double s1,s2,s3,s4,s5;
   double aggregate,percentage;
   Scanner scanner=new Scanner(System.in);
  System.out.println("Enter subject marks1");
    s1=scanner.nextDouble();
  System.out.println("Enter subject marks2");
    s2=scanner.nextDouble();
  System.out.println("Enter subject marks3");
    s3=scanner.nextDouble();
  System.out.println("Enter subject marks4");
    s4=scanner.nextDouble();
  System.out.println("Enter subject marks5");
    s5=scanner.nextDouble();
     aggregate=s1+s2+s2+s4+s5;
     percentage=aggregate/500.0*100;
     System.out.println("Aggregate Marks"+aggregate);
     System.out.println("Percentage "+percentage);
   
    }
     }


   