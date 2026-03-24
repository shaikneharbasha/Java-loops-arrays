class Main
{
 public static void main(String[]args){
   
   int num=9102 ,max=0,min=9,rem=0;
    while(num!=0){
     if(num==0){
     min=max=0;
     }
    rem=num%10;
    if(rem>=  max){
      max=rem;
         }
     if(rem<=min){
      min=rem;
          }
      num=num/10;
      }
     
  System.out.println(max);
  System.out.println(min);
   }
}  