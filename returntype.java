class Main{
  public static void main(String args[]){
      Demo d1=new Demo();
         d1.m1();
         System.out.println( d1.m2());
      }
   }
  class Demo{
       void m1(){
             
             System.out.println("method1 no returntype");
             }
     int m2(){
                  int i=0;
                for( i=0;i<=10;i++)
               
                  System.out.println("method2 returntype");
                         return i;
                 
                 }
                  
              }