class Main
{
     public static void main(String[] args)
{
        int[][] a=new int[][]{{1,2,3,4},{1,2,3,4}};
                int d,sum;
                 System.out.println(a.length);//print no of rows(5) 
             System.out.println(a[0].length);
            if(a.length==a[0].length ||a.length<a[0].length)
             {    d=Math.abs(((a.length)-(a[0].length)));

            
        
              
            for(int x=0;x<a.length;x++)
             {  
                   sum=0;
             for(int y=(a[0].length-1)-d;y>=0 ;y--)
               {
                      sum=sum+a[x][y];
                                        }
                  System.out.println(sum);

             }}


         else if(a.length>a[0].length)
            {
                d=Math.abs(((a.length)-(a[0].length)));
            
                    
            for(int x=0;x<a[x].length;x++)
             {  
                   sum=0;
             for(int y=0  ;y<a.length ;y++)
               {
                      sum=sum+a[y][x];
                                        }
                  System.out.println(sum);

             }}
    }}


 