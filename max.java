class Main{
public static void main(String args[]){
     int num=345678923,count=0,min=0,norm=0,max=0,rem=0;
        
      while(num!=0)
      {
      count++;
       rem=num%10;
      if(rem>=1&&rem<=4)
       {
           min++;
        
         
        }
        
       else if(rem==5)
         {
            norm++;
           
            }
       else 
{ 
           max++;
   
           }
           num=num/10;
        }
       System.out.println(min+"\n"+max+"\n"+norm);
       }}
