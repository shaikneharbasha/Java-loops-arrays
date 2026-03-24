import java.util.Scanner;
class Main{
  public static void main(String [] args){
     Scanner sc=new Scanner(System.in);
      char[] ch=new char[6];
     System.out.println("enter characters in array");
      int x=0;
     for(x=0;x<ch.length;x++)
      ch[x]=sc.next().charAt(0);
    System.out.println("display characters in array");
      for(x=0;x<ch.length;x++)
     System.out.println(ch[x]);
   }
}
       