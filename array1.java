import java.util.Scanner; 
class Main
{
	public static void main(String args[])
	{
    Scanner sc=new Scanner(System.in);

        int[] var=new int[6];
        String[] s=new String[6];
   System.out.println("enter elements in array");
       int x=0;
   for( x=0;x<var.length;x++)
  var[x]=sc.nextInt();
       
    System.out.println(" elements in array are");

    for( x=0;x<var.length;x++)


   
  System.out.println(var[x]);
  System.out.println("length of an array is"+(var.length));
    

  System.out.println("enter strings in array");
   int y=0;
    for(y=0;y<s.length;y++)
     s[y]=sc.next();
      System.out.println("diplay the strings in array are");
       for(y=0;y<s.length;y++)
       System.out.println(s[y]);
           
  

  
   }}



