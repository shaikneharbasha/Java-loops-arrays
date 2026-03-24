class Main
{
     public static void main(String[] args)
{
        int[][] a=new int[][]{{1,2,3,4},{1,2,3,4},{1,2,3,4},{1,2,3,4},{1,2,3,4}};
            System.out.println(a.length);//print no of rows(5) 
             System.out.println(a[0].length);// print no of columns(4)
              int x,y;
             for( x=0;x<a.length;x++)
             
              {
                  for( y=0;y<a[x].length;y++)
                   {
                        System.out.print(a[x][y]+" ");
                    }
                     System.out.println(" ");
              }

  }
}