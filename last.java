import java.util.Scanner;
 class Main{
 public static void main(String args[]){
   int a;
  Scanner sc=new Scanner(System.in);
   System.out.println("Enter a Number");
    a=sc.nextInt();
    int b=a%10;
     System.out.println("last digit of given Number : " +b);
 
     if(b%2==0){
     System.out.println("it is Even Number");
     }
    else{
     System.out.println("it is odd Number");
    }}}

  