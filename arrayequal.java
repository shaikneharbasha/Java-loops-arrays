class Main
{
 public static void main(String[] args)
{
   int[] a=new int[]{10,30,20};
    int[] b=new int[]{10,20,40};
           int count=0;
   
      if(a.length==b.length)
      {		
           for(int x=0;x<a.length;x++){
             count=0;
            for(int y=0;y<b.length;y++){
               if( a[x]==b[y])
                  count++;
                 }
           }
      }
           if(count==1)
            System.out.println("anagomous");
            else
            System.out.println("not anagomous");
    }
}
       
          
          
            