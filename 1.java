class Main {
public static void main(String ards[]){
  int x=0;
  for(x=1;x<=100;x++){
      
int n=x,count=0,i=0;
  for( i=1;i<=n;i++){
   if(n%i==0)
    count++;
   }
    if(count==2){
    System.out.println(n+"it is prime");
     }}}}