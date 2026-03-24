class Main{
  public static void main(String args[]){
    int num=16 ,i=1,count=0;
     for(i=1;i<=num;i++)
      {  if(num%i==0)
         count++;//for a prime number factors 2 so if count=2 then it is a prime
 }
        if(count==2){
           
      System.out.println("it is a prime");
}
        else{
           System.out.println("it is not a prime");
             }
          
       }}