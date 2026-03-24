class Main{
public static void main(String args[]){
   int num=2514,count=0,var=1 ;
     while(num!=0)
  { 
    int digit=num%10;
      var=var*digit;
       
     
     num=num/10;
     count++;
    }
      System.out.println("Multiplication of digits="+var);

      System.out.println("count="+count);
      }}