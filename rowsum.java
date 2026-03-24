class Main
{
     public static void main(String[] args)
{
        int[][] a=new int[][]{{1,2,3,4},{4,5,6,5},{7,8,9,7 }};
        
                int sum=0;
            for(int x=0;x<a.length;x++)
             {  
                   sum=0;
             for(int y=a[x].length-1;y>=0 ;y--)
               {
                      sum=sum+a[y][x];
                                        }
                  System.out.println(sum);

             }
  }
 }