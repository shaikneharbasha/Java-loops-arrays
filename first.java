import java.util.Scanner;  
class Main
{
	public static void main(String args[])
	{
      Scanner sc=new Scanner(System.in);

        System.out.println(" enter  integers into array");
   int[] var=new int[7];
     int x=0;
      for( x=0;x<var.length;x++)
        var[x]=sc.nextInt();
                  
       System.out.println("elements in array are");
        for( x=0;x<var.length;x++)
        System.out.println(var[x]);
        int search=50,count=0,l=-1;
        for( x=0;x<var.length;x++){
             if(var[x]==search){
             if(count==0){
               count++;
             System.out.println("first occurannce at"+x);
               }
              l=x;
           }
           }
           if(l==-1)
             System.out.println("element not found");
           else
           System.out.println("last occurance at"+x);
           
           
         
     

 
 }}
           
              
          
        
       
        