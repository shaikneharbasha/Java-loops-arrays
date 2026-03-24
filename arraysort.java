import java.util.Arrays;

class Main
{
 public static void main(String[] args)
{
       int a[]= new int[]{12,13,1010,29,18,6};
         
          int firstmin=Integer.MAX_VALUE;
          int secondmin=Integer.MAX_VALUE;
          int firstmax=Integer.MIN_VALUE;
          int secondmax=Integer.MIN_VALUE;
              int index=0;
           
          for(int x=0;x<a.length;x++)
          {
                if(a[x]<firstmin)
                 {
                   secondmin=firstmin;
                   firstmin=a[x];
                  }
                else if(a[x]>firstmin&&a[x]<secondmin)
                {
                   secondmin=a[x];
                 }
         
         }
          for(int x=0;x<a.length;x++)
          {
                if(a[x]>firstmax)
                 {
                   secondmax=firstmax;
                   firstmax=a[x];
                    index=x;
                  }
                else if(a[x]<firstmax&&a[x]>secondmax)
                {
                   secondmax=a[x];
                 }
         
         }

       
          System.out.println(firstmin);
          System.out.println(secondmin);
          System.out.println(firstmax+" "+index);
          System.out.println(secondmax);
          System.out.println("product="+secondmax*secondmin);
          System.out.println("product="+firstmax*firstmin);
          
          
       
 }
 }