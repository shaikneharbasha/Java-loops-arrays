class Main
{
	public static void main(String args[])
	{
           
        int[] a=new int[]{10,20,30,40,50,60,70,80,90,100,30,10,25,56,30};//max element
            int max=a[0];
            for(int x=1;x<a.length;x++){
                if(max<a[x]){
                 max=a[x];
                 }
             }
           System.out.println(max);
       }
  }