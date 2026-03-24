import java.util.Scanner;
class Main{
 public static void main(String args[]){
  int days;  
 Scanner sc= new Scanner(System.in);
  System.out.println(" Enter No of days the member is late to return ");
    days=sc.nextInt();
    if(days==0&&days<=5){
    System.out.println("The fine is 50 paise");
     }
    else if(days>=6&&days<=10){
       System.out.println("The fine is one Rupee");
      }
     else if(days>10&&days<=30){
      System.out.println("The fine is 5 Rupees");
       }
     else{
      System.out.println("The membership will be cancelled");
    }}}



    
