class Main{
  public static void main(String args[]){
  int num=453457,rem=0,fact=1,sum=0;
    while(num!=0){
      rem=num%10;
        fact=1;
        sum=0;
       for(int i=rem;rem>=1;rem--){
      fact=fact*rem;
     // sum=sum+fact;
   //  System.out.println(fact);
         }
       num=num/10;
   System.out.println(fact);

      }}}