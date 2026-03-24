class Main
{
 public static void main(String[]args){
   int n=2025,rem=0,sum=0,count=0,copy=n,copy1=n,res=0;
      double d=0;
  
    
    while(n!=0){
      count++;
       n=n/10;
       }
    // System.out.println(count);
     if(count%2==0){
       d=Math.pow(10,count/2);
      
       while(copy!=0) {
       rem=(int)(copy%d);
        sum=sum+rem;
         res=sum*sum;
        copy=(int)(copy/100);
          }
         if(res==copy1){
         System.out.println("technology number");
  }
         else{
        System.out.println("not a technology number");
             }
      }}}




