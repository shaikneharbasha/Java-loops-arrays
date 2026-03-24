class Main{
  public static void main(String args[]){
    int num=199,sum=0,rem=0,tem=num;

while(tem >9){                                                                                                                                                                                                                            
    


        sum=0;

     while(tem!=0)
     {
      rem=tem%10;
        sum=sum+rem;
  
       tem=tem/10;
    }
    tem=sum;
    }
      if(tem==1)
       System.out.println("inva number");
       else
        System.out.println(" not a inva number");

        
         }}
      