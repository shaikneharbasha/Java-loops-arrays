class Main
{
 public static void main(String[]args){
   int n=45,rem=0,sum=0,square=0;  
    square=n*n;
    while(square!=0){
      rem=(square%10);
       sum=sum+rem;
       square=square/10;
       }
       if(sum==n){
        System.out.println("it is evil number");
           }
       else{
          System.out.println("it is  not evil number");
            }
          }}