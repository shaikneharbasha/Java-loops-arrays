class Main{
  public static void main(String args[]){
 int n=7 ,fib1=0,fib2=1, next=0;
     for(int i=3  ;i<=n;i++){
     
             next=fib1+fib2;
             fib1=fib2;
              fib2=next;
         System.out.println(next); 
 }} }