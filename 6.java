class Main
{
 public static void main(String[]args){
   
   int num=186212389 ,max=0,rem=0,copy=num,rem1=0;
    while(num!=0){
        max=0;
      rem=num%10;
    if(rem>max  ){
      max=rem;
  System.out.println(max);
        
     }
         
    
      num=num/10;
      }


  

   }
}   