 import java.util.Scanner;
class Main{
  public static void main(String [] args){
     Scanner sc=new Scanner(System.in);
     System.out.println("enter  no characters in array");
    int n=sc.nextInt();
    char[] ch=new char[n];
       int count=0;
     System.out.println("enter characters in array");
      int x=0;
     for(x=0;x<n;x++){
      ch[x]=sc.next().charAt(0);
         
      
  
            count++;}
        System.out.println(count);
        }}

            