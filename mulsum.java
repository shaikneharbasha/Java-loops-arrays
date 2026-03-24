class Main{
public static void main(String args[]){
     int num=335667492,count=0,product1=1,product2=1 ;
        
      while(num!=0)
      {
      count++;
      if(count==1||count==7||count==6||count==5)
       {
          product1=product1*(num%10);
        }
        
       else
         {
          product2=product2*(num%10); 
           }
           num=num/10;
           }
             System.out.println(product1+product2);
         }
       
       }
