class Main
{
 public static void main(String[] args)
{
       int a[]= new int[]{12,10,12,13};
       boolean b[]=new boolean[a.length];
           int count=1;
            int mincount=a.length;
            int leastrepeated=-1 ;
            
  
            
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
        
      if(count<mincount){
           mincount=count;
          leastrepeated=a[x];
          } }
       System.out.println( "leastrepeated element="+leastrepeated);
       System.out.println( "frequency="+mincount);

       
      }
 }