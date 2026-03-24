import java.util.Scanner;
 class Main{
   public static void main(String args[]){
    int BasicSalary;
    Scanner scanner =new Scanner(System.in);
     System.out.println("Enter Basic Salary");
      BasicSalary=scanner.nextInt();
      double allowance=0.4*BasicSalary;
     double rent=0.2*BasicSalary;
       System.out.println("Allowance:"+allowance);
        System.out.println("Rent:"+rent);
        double remaining=BasicSalary-(allowance+rent);
         System.out.println("Remaining Salary:"+remaining);
   }}

        

     

            
     