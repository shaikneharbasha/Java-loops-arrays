class Main
{
 public static void main(String[] args)
{
       int a[]= new int[]{12,10,13,10,13,14,13,10,4,5,8,16,1};
       boolean b[]=new boolean[a.length];
           int count=1;
           int smallunique=Integer.MAX_VALUE;
            int x,y;
         for( y=0;y<a.length;y++)
         {
              if(b[y]==true){
                continue;
                           }
           count=1;
          for( x=y+1;x<a.length;x++)
         {
             if(a[y]==a[x])
             {
               count++;
               b[x]=true;
              }
         }
       if(count==1)
      {
           if(a[y]<smallunique)
           {
                smallunique=a[y];
           }
         
      }

     }      System.out.println(smallunique);

}
}

         