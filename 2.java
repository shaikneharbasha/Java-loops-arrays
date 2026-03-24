class Main {
public static void main(String ards[]){
   
  for(int i=121;i<=500;i++){
int n=i,rev=0,copy=n;
   while(n!=0){
    rev=rev*10+(n%10);
      n=n/10;
     }
      
   if(rev==copy){
   
   System.out.println(copy+"isa palindrome");
  

    }}}}