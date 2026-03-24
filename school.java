import java.util.Scanner;  
class Main
{
 public static void main(String[]args){
  int fee=100000;
  double per;
  int  Totalfee=0;
   int sch=20000;
   
  Scanner scanner=new Scanner(System.in);
  System.out.println("Enter percentage");
   per=scanner.nextDouble();
    if(per>=90)
     {
      System.out.println("you got 20% scolarship=20000\n"+"You moved to'A' Section");
      
     
       Totalfee=fee-sch;
       System.out.println("After scholarship then Total fee="+Totalfee);
        
       System.out.println("Name:Nehar\n"+"fee:"+fee+"\n"+"After Scholarship Total fee:"+Totalfee);
         }
     
      

   }
}