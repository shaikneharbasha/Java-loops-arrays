class Main
{
 public static void main(String[] args)
{
       int a[]= new int[]{12,10,12,10,12};
       boolean b[]=new boolean[a.length];
           int count=1;
            int maxcount=1;
            int mostrepeated=-1;
            

            
        for(int x=0;x<a.length;x++){

           if(b[x]==true){
              continue;
                         }
             count=1;
       for(int y=x+1;y<a.length;y++){
           if(a[x]==a[y]){
              count++;
               b[y] =true;  
            }
                      }
        
      if(count>maxcount){
           maxcount=count;
          mostrepeated=a[x];
          } }
      if(mostrepeated==-1){
       System.out.println( "mostrepeated element not found");

                         }
       else{
          System.out.println( "mostrepeated element="+mostrepeated);
       System.out.println( "frequency="+maxcount);
          }
         
        
       
      }
 }
          