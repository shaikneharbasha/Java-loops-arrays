import java.util.Scanner;
class Main{
 public static void main(String args[]){
  int age;  
 Scanner sc= new Scanner(System.in);
  System.out.println("Health is Excellent or Poor");
   String input=sc.next();
   System.out.println("age is");
     age=sc.nextInt();
   System.out.println("lives in Village or Town");
    String live=sc.next();
     System.out.println("Gender is male or female");
    String gender=sc.next();


   if(input=="exellent"&&live=="town"&& age>=25&&age<=35&&gender=="male"){
    System.out.println("get premium=2rs");
    System.out.println(" He get maximum amount insured=200000Rs");

}

   else if(input=="exellent"&&live=="town"&& age>=25&&age<=35&&gender=="female"){
    System.out.println("get premium=3rs");
    System.out.println(" she get maximum amount insured=100000Rs");
      }
    else if(input=="poor"&&live=="village"&& age>=25&&age<=35&&gender=="male"){
    System.out.println("get premium=6rs");
    System.out.println(" He get maximum amount insured=10000Rs");
     }
    else{
      System.out.println(" He/she not get any insurance");

    

 
   

   
  }}}