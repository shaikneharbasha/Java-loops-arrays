 class Main
{
     public static void main(String[] args)
{
   int[] a=new int[]{5,5,3,4,3,2,7,9,9};
   boolean[] b=new boolean[a.length];
          int count;
          int x,y;

    for( x=0;x<a.length;x++){

           if(b[x]==true){
              continue;
                         }
             count=1;
       for( y=x+1;y<a.length;y++){
           if(a[x]==a[y]){
              count++;
               b[y] =true;  
            }
                      }
         if(count==2&&a[x]%2!=0)
            {
              System.out.println(a[x]);
             }
        }
   }
 }