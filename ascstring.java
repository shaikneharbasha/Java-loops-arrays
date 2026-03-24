 class Main
{
    public static void main(String[] args)
      {
         String[] a=new String[]{"Hello","all","good","morning","Have","a","nice","day" };
         int b;
         int min=0; 
         int max=0;
          for(int x=0;x<a.length;x=x+2)
              {
                min=x;
                 for(int y=x+2;y<a.length;y=y+2)
                       {
                           if(a[min].compareTo(a[y])>0)
                               {  
                                  min=y;
                                }
                       }
                                      String temp=a[min];
                                        a[min]=a[x];
                                        a[x]=temp;
                  
                }
                     for(String tem:a)
                         System.out.println(tem);
    }
}
                    