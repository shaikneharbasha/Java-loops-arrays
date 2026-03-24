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
  void right(int[] b){
       int r=4; 
        for(int y=0;y<r;y++){ 
       int copy=b[b.length-1];
    
       for(int i=b.length-1 ;i>0;i--){
          
         b[i]=b[i-1];
          }
        b[0]=copy;
           }
          
      for(int t:b)
     System.out.println(t);
       
       
  }
}