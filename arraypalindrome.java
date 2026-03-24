 class Main
{
	public static void main(String args[])
	{
   int[] var=new int[]{121,131,30,40};
          for(int x=0;x<var.length;x++){

    int num=var[x],rev=0,copy=var[x];
      while(num!=0){
       rev=rev*10+(num%10);
         num=num/10;  
        }
       if(rev==copy){
         System.out.println(var[x]+" "+"is palindrome");
                  }
       }}
   }