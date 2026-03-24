 class Main
{
	public static void main(String args[])
	{
  int num=476373,count=0,product=1,rev=0,rem=0,count1=0;
  int copy=num;
   while(num!=0){
    rev=rev*10+(num%10);
   count++;
    num=num/10;
   }

  

  while(rev!=0){
    
     rem=rev%10;
      count1++;
    if(count1>=2&& count1<count){
    


    
   product=product*rem;
 }
      
     rev=rev/10;
}
System.out.println(product);
 


}}

    