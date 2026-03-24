class Main{
  public static void main(String args[]){
 int  num=12,even=0,odd=0;

      while(num!=1){
      if(num%2==0){
       
              even=num/2;
              num=even;
         System.out.println(even);}
     else{
        odd=3*num+1;
         num=odd;         
      System.out.println(odd);
   }}}}
