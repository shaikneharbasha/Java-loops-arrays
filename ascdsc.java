 class Main
{
    public static void main(String[] args)
      {
         int[] a=new int[]{12,2,3,13,36,37,12};
         int b;
         int min=0; 
         int max=0;
          for(int x=0;x<a.length;x=x+2)
              {
                min=x;
                 for(int y=x+2;y<a.length;y=y+2)
                       {
                           if(a[min]>a[y])
                               {  
                                  min=y;
                                }
                       }
                                    int temp=a[min];
                                        a[min]=a[x];
                                        a[x]=temp;
                  
                }
                          
           

           for(int x=1;x<a.length;x=x+2)
              {
                max=x;
                 for(int y=x+2;y<a.length;y=y+2)
                       {
                           if(a[max]<a[y])
                               {  
                                  max=y;
                                }
                       }
                                    int tem=a[max];
                                        a[max]=a[x];
                                        a[x]=tem;
                  
                }
                 
                      for(int t:a)
                    System.out.println(t);












      }
} 
