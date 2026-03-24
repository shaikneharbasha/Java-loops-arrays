class Main
{
 public static void main(String[] args)
{
       int a[]= new int[]{12,10,13,10,13,14,13,10};
       boolean b[]=new boolean[a.length];
           int count=1; 
            int  largestduplicate=0;

            
        for(int x=0;x<a.length;x++)
        {
           if(b[x]==true){
              continue;
                         }
             count=1;
       for(int y=x+1;y<a.length;y++)
       {
           if(a[x]==a[y]){
              count++;
               b[y] =true;  
            }
                      }
        
      if(count>1){
    
       if(largestduplicate<=a[x]){
          largestduplicate=a[x];
           }
            }}
       System.out.println("largestduplicate="+largestduplicate);
      }
 }
          