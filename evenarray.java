import java.util.Scanner;  
class Main
{
	public static void main(String args[])
	{
      Scanner sc=new Scanner(System.in);

        System.out.println(" enter  integers into array");
   int[] var=new int[7];
       int x=0,count=-1;
    for(x=0;x<var.length;x++)
       var[x]=sc.nextInt();
     System.out.println(" display  integers into array only even indexes");
       for(x=0;x<var.length;x+=2){
   
            
          System.out.println(var[x]);}
              
       
                 System.out.println("odd indexes are");
                  for(x=1;x<var.length;x+=2){
               

           System.out.println(var[x]);}
            
        }}
          