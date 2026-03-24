import java.util.Scanner;
 class Main{
   public static void main(String args[]){
    
    Scanner sc =new Scanner(System.in);
     System.out.println("Enter character");
      String input=sc.next() ;
      if(input.length()==1){
      
       char ch=input.charAt(0 ) ;
      if(ch>='A' && ch<='Z'){
       System.out.println("capital letters");
           ch=(char)(ch + 32);
       System.out.println("lowercase letter"+ch);

        }
       else if(ch>='a'&&ch<='z'){
        System.out.println("non capital  l etters");
         } 
         else if(ch>='0'&&ch<='9'){
         System.out.println("Number");
           }
          else  {
           System.out.println("speacial symbols");
                }
             }else{
            System.out.println("it is not a character");

           
            

        
        }}}  