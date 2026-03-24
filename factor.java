class Main{
  public static void main(String args[]){
    int num=16000 ,i=1,count=0;
     for(i=1;i<=num;i++)
      {  if(num%i==0)
         count++;
 }
        if(count<=10){//if factors lessthan 10
           
      System.out.println("it is a normal number ");
}
        else{
           System.out.println("it is a speacial number");
             }
          
       }}