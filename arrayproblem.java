class Main
{
     public static void main(String[] args)
{
   int[] a=new int[]{5,2,1,1,3,2,3,3,1,6,7};
   boolean[] b=new boolean[a.length];
      int count;
      int product=1;
      int sum=0;
       int first=a[0];
        int count1=0;
            
    for(int i=0;i<a.length;i++)
       {
           if(a[i]==first)
              count1++;
            }

             if(count1>1)
            {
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
                 sum=sum+a[x];
         
               }
          }
      
        System.out.println(sum);
     } else
     {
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
              if(count==1)
             { 
                   product=product*a[x];
                       
              }}
               System.out.println(product);
              
            }  
         

        
   }
    }
 