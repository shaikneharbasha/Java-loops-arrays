class Main
{
     public static void main(String[] args)
{
        int[][] a=new int[][]{{1,2,3},{4,5,6},{7,8,9}};
        
                int d=0,d1=0;
            for(int x=0;x<a.length;x++)
             {
                  d=d+a[x][x]; 
               // System.out.println(d+" ");
              }
                    System.out.println("sum of elements in diogonal1="+d);

                 for(int x=0,y=a[x].length-1;y>=0;x++,y--)
                 {
 
             
                    d1=d1+a[x][y];
                }
                 System.out.println("sum of elements in diogonal2="+d1);
                  System.out.println("difference of diagonal="+(d-d1));
                             
                

                   
              

  }
}