 class Main
{
	public static void main(String args[])
	{
    int num=112232222;
  int count=0;
     int temp1=0;
     while(num!=0){
     int  rem=num%10;
     int  temp=rem;
   
     if(temp1==temp){
       count++;
      System.out.println("repeated");} 
      else
        temp1=rem;
      num=num/10;
       }}}  