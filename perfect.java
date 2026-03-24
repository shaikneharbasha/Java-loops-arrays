import java.util.Scanner;
 class Main{
 public static void main(String args[]){
   int a;
  Scanner sc=new Scanner(System.in);
   System.out.println("Enter a Number");
    a=sc.nextInt();
    
    double b= Math.sqrt(a);
    int c=(int)(b);
     if(b==c){
     System.out.println("it is a perfect Number");
    }
   else{
    System.out.println("it is not a perfect Number");

     }}}