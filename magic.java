class Main{
  public static void main(String args[]){
    int num=1729,sum=0,rem=0,tem=0;

while(num >9){
     tem=num;
        sum=0;

     while(tem!=0)
     {
      rem=tem%10;
        sum=sum+rem;
  
       tem=tem/10;
    }
    num=sum;
    }
      if(num==1)
       System.out.println("magic");
         }}
      
       
