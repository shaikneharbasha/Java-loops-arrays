class Main
{
  public static void main(String[] args)
   {
        String[]  s=new String[]{"HELLO","ALL","GOOD","MORNING","TO","ALL"};
        String[] b=new String[s.length];

           int j=0;
             
            for(int x=0;x<s.length;x++)
                {
                   if(x%2!=0)
                     { 
                     b[j]=s[x];
                     j++;
                      }
                }
                for(int y=0;y<b.length;y++)
                  {
                       int min=y;
                for(int i=y+1;i<b.length/2;i++)
                    {
                         if(b[i].compareTo(b[min])<0){
                            min=i;}
                    }
                       String temp=b[min];
                           b[min]=b[y]; 
                            b[y]=temp;
                    
                 }
      

                  j=0;
              for(int z=1;z<s.length;z=z+2)
                   {
                      s[z]=b[j];
                   }
             for(String temp:s)
             System.out.println(temp);

   }
}
        