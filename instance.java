class Main{
  public static void main(String args[]){
      Demo d1=new Demo(); 
      Demo d2=new Demo();
 d1.roll=98;d1.name="rajesh";d1.email="TYUJH@gmail.com"; //to give value for instance variable object dot variable
    
d1.m1(); 
d2.m1(); 
              }
   }
  class Demo{
        int roll;//instance variable
        String name,email;
       void m1(){
             
             System.out.println(roll+" "+name+" "+email);
             }
  }