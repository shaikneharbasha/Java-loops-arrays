class Main
{
     public static void main(String[] args)
{
        int[][] a=new int[][]{{1,2,3},{4,5,6},{7,8,9}};
        
                int transpose;
            for(int x=0;x<a.length;x++)
             {
               for(int y=0;y<a[0].length;y++)
                {
                   transpose=a[y][x];
                   System.out.print(transpose+" ");

                }
                System.out.println(" ");

                }

                   
              

  }
}