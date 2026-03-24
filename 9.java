class Main
{
 public static void main(String[]args){
   int n=132,rem=0,sum=0,product=1;
 
    while(n!=0){
      rem=(n%10);
       sum=sum+rem;
       product=product*rem;
       n=n/10;
       }
     if(sum==product){
        System.out.println("it is power number");
           }
       else{
          System.out.println("it is  not powernumber");
            }
          }}
