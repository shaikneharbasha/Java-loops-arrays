import java.util.Scanner;  
class Main
{
	public static void main(String args[])
	{
           Scanner sc=new Scanner(System.in);
            System.out.println("enter Rotation Value");
             int r=sc.nextInt();
           
        int[] a=new int[]{10,20,30,40,50,60,70,80,90,100};
                  for(int tem:a)
             System.out.println(tem);
             System.out.println();
   
         
          for(int i=1;i<r;i++){
            int copy=a[0];
           for(int x=0;x<a.length-1;x++){
                a[x]=a[x+1];             
                }
                a[a.length-1]=copy;
                 }
               
             for(int temp:a)
             System.out.println(temp);
             }}
          