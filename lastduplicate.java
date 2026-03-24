class Main
{
     public static void main(String[] args)
{
   int[] a=new int[]{1,2,1,1,3,2,3,3,1};
   boolean[] b=new boolean[a.length];
      int count;
      int lastduplicate=-1;
    for(int x=0;x<a.length;x++)
    {  
           if(b[x]==true)
              {
                 continue;
               }   
       count=1;
       for(int y=x+1;y<a.length;y++)
        {
              if(a[x]==a[y])
                {
                  count++;
                   b[y]=true;
                 }
        }
       if(count>1){
         lastduplicate=a[x];
          
                  } 
   }
    System.out.println(lastduplicate);

}
}