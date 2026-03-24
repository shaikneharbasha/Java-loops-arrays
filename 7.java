class Main
{
 public static void main(String[]args){
   
   int num=21024561 ,max=0,rem=0;
    while(num!=0){
      
     if(num==0){
         max=0;
     }
    rem=num%10;
        
    if(rem>=  max){
      max=rem;

      }
            num=num/10;
         }
     System.out.println(max);

       
         
    

      
     
 
   }
}  