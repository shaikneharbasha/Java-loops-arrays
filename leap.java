class Main{
  public static void main(String args[]){
    int i=1543,count=0;
     for(i=1543;i> 1150;i--)
      {  if((i%4==0&&i%100!=0)||i%400==0)
           count++;
 
       
      System.out.println("it is a leap year  "+i);
        }
        System.out.println(count);

       }}