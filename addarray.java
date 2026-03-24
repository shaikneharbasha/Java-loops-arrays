class Main
{
     public static void main(String[] args)
{
        int[][] a=new int[][]{{1,2,3},{4,5,6}};
         int[][] b=new int[][]{{7,8,9},{1,2,3}};
         int[][] c=new int[a.length][a[0].length];
            for(int x=0;x<a.length;x++)
             {
               for(int y=0;y<a[0].length;y++)
                {
                   c[x][y]=a[x][y]+b[x][y];
                   System.out.print(c[x][y]+" ");

                }
                System.out.println(" ");

                }

                   
              

  }
}