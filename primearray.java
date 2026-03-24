class Main
{
     public static void main(String[] args)
{
        int[][] a=new int[][]{{1,7,5},{3,5,7},{5,8,5}};
        
                int count=0,count1=0;
            for(int x=0;x<a.length;x++)
             {  
                  
             for(int y=0;y<a[x].length ;y++)
               {        count=0;
                   for(int i=1;i<=a[x][y];i++)
                      
                     if(a[x][y]%i==0)
                         {  
                           count++;
                  // System.out.println(count);
                           }
                      if(count==2)
                          count1++;
                   //System.out.println(a[x][y]);
                   
               }
            } 
                    System.out.println(count1);    
             
  }
 }