class Main
{
   public static void main(String[] args)
     {
         int[] a=new int[]{10,20,30,40,50,60,70,80,90,100};
           int  insert=67;
     
                 for(int x=1;x<a.length;x++)
                    {
                       if(a[x-1]<=insert&&insert<=a[x]){
                              
                              
                              a[x-1]=insert;
                     
                                  break;
                         
                                }
                    }

        
                






         for(int temp:a)
            System.out.println(temp);
   }
}