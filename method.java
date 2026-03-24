class Main{
  public static void main(String args[]){
      Demo d1=new Demo();
         d1.palindrome();
         d1.factorial();
      }
   }
  class Demo{
       void palindrome(){
               int n=121,rev=0;
                while(n!=0){

                rev=rev*10+(n%10);
                n=n/10;
              }
             System.out.println(rev+"it is a palindrome");
             }
     void factorial(){
                  int fact=1;
               for(int i=7;i>=1;i--){
                 fact=fact*i;
                  }
                  System.out.println("factorial of 7 is"+fact);
                 
                 }
              }