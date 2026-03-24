class Main{
public static void main(String args[]){
   int num=125,count=0,var=0 ;
     while(num!=0)
  { 
      var=var + num%10;
    
     
     num=num/10;
     count++;
    }
      System.out.println("sum of digits="+var);

      System.out.println("count="+count);
      }}