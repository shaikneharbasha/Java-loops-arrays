import java.util.Scanner;
class Main{
 public static void main(String args[]){
  Scanner sc=new Scanner(System.in);
   int m1=sc.nextInt();
   int m2=sc.nextInt();
   int m3=sc.nextInt();
   String name=sc.next();
   double per=sc.nextDouble();
   char ch=sc.next().charAt(0);
   System.out.println("enter name"+name);

   System.out.println("enter m1,m2,m3");
    per=(m1+m2+m3)/30.0*100;
    System.out.println("percentage"+per);
      System.out.println("grade"+ch);

}}

    
   