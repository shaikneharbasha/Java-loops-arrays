class Main{
public static void main(String args[]){
   int num=244431,count=1,var=1 ;
     while(num!=0)
  { 
    int digit=num%10;
      if(digit%2==0){
          var=var*digit;
       
        }
     else{
          count=count*digit;
      
       
       
     }
     num=num/10;
     
    }
      System.out.println("Multiplication of even digits="+var);
       System.out.println("Multiplication of odd digits="+count);
      System.out.println(count + var);

     
      }}