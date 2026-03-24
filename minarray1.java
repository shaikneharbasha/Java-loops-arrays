class Main
{
     public static void main(String[] args)
{
        int[][] a=new int[][]{{17,7,5},{3,5,7},{5,8,5}};
        
                int min=Integer.MAX_VALUE;
                int max=Integer.MIN_VALUE;
            for(int x=0;x<a.length;x++)
             {  
                  
             for(int y=0;y<a[x].length ;y++)
               {  
                 if(a[x][y]<min)
                    min=a[x][y];
                 }
            }
              System.out.println("min="+min);


              for(int x=0;x<a.length;x++)
             {  
                  
             for(int y=0;y<a[x].length ;y++)
               {  
                 if(a[x][y]>max)
                    max=a[x][y];
                 }
            }
              System.out.println("max="+max);



      }
 }     