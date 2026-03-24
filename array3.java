import java.util.Scanner;  
class Main
{
	public static void main(String args[])
	{
      Scanner sc=new Scanner(System.in);

        System.out.println(" enter  integers into array");
   int[] var=new int[6];
       int x=0;
    for(x=0;x<var.length;x++)
       var[x]=sc.nextInt();
     System.out.println(" display  integers into array in reverse order");
       for(x=((var.length-1)/2);x>=0;x--){
          System.out.println(var[x]);}
        for(x=((var.length-1)/2)+1;x<var.length;x++){
          System.out.println(var[x]);}
        
        
     }}