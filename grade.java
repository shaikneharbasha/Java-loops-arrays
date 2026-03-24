import java.util.Scanner;
class Main{
 public static void main(String args[]){
  int m1,m2,m3,m4,m5; 
   int total;
    double per; 
 Scanner sc= new Scanner(System.in);
   
  System.out.println("Enter Student marks \n"+"m1=");
    m1=sc.nextInt();

  System.out.println("Enter Student marks \n"+"m2=");
   m2=sc.nextInt();

  System.out.println("Enter Student marks \n"+"m3=");
    m3=sc.nextInt();

  System.out.println("Enter Student marks \n"+"m4=");
    m4=sc.nextInt();

 System.out.println("Enter Student marks \n"+"m5=");
 m5=sc.nextInt();


    total=m1+m2+m3+m4+m5;
    if(m1>=35&&m2>=35&&m3>=35&&m4>=35&&m5>=35){
     System.out.println("You are Pass");
       per=total/500.0*100;
       if(per<=100&&per>90){
         System.out.println("You got 'A+'");
          }
        else  if(per<=90&&per>80){
         System.out.println("You got 'A'");
          }

       else if(per<=80&&per>70){
         System.out.println("You got 'B'");
          }
        else if(per<=70&&per>60){
         System.out.println("You got 'C'");
          }
          else if(per<=60&&per>50){
         System.out.println("You got 'D'");
          }
          else if(per<=50&&per>=35){
         System.out.println("You got 'E'");
          }
         else {
         System.out.println("You have Failed");
          }
          }
         else{
          System.out.println("You have Failed");
               }}}
            
          



        

        

    