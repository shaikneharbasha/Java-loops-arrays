import java.util.Scanner;
 class Main{
   public static void main(String args[]){
    double cp,sp;
    double profit,loss;
    Scanner scanner =new Scanner(System.in);
     System.out.println("Enter cost price");
     cp=scanner.nextDouble();
     System.out.println("Enter selling price");
      sp=scanner.nextDouble();
       if(sp>cp){
         profit=sp-cp;
        
       System.out.println("we got profit:"+profit);
       }
      else{
       loss=cp-sp;
       System.out.println("we got loss:"+loss);
        }
        }}

     
