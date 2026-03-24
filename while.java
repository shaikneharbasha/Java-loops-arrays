 class Main{
 public static void main(String args[]){
int num=4567,count=0,var=0,even=0,odd=0; 
 while(num!=0)
 {
   var=num%10;
   //


sSystem.out.println(var);
  
   if(var%2==0) 
       even++;
  // System.out.println(" It is even");
   else 
        odd++;
  // System.out.println(" it is odd");
     num=num/10;
    count++;

  
      
}
     
 System.out.println("evencount="+even);
   System.out.println("oddcount="+odd);

     }}


    