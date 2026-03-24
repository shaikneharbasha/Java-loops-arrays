class Main
{
	public static void main(String args[])
	{
          
        	int[] a=new int[]{10,4,30,40,5};
           	int min=0;
                
           for(int x=0;x<a.length;x++)
	    {
          	if(a[min]>=a[x])
		{
            		min=x;
                       }}
            		int temp=a[min];
        	 	a[min]=a[0];
         		a[0]=temp;
                  
   		// System.out.println(min);
    		 for(int t:a)
     		System.out.print(t+" ");
    
  }
}