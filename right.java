class Main
{
	public static void main(String args[])
	{
              Main m=new Main();
        int[] a=new int[]{10,20,30,40,50,60,70,80,90,100};
          for(int temp:a)
            System.out.println(temp+"\t");
             System.out.println();
            
         m.right( a);
         }
  void right(int[] a){
       int r=4;  
       for(int i=a.length-r ;i<a.length;i++)
       System.out.println(a[i]);
       for(int j=0;j<a.length-r;j++)
       System.out.println(a[j]);
       
  }
 }
   