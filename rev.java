class Main{
public static void main(String args[]){
     int num=12000,count=0,rev=0,rem1=0,count1=0,count2,result=0,r=0;
        
      while(num!=0)
      {
      int rem=num%10;
       rev=rev*10+rem;{
    //  System.out.println(rem);
         }
       count++;
       num=num/10; 
       }
        
       while(rev!=0)
       {
         rem1= r*10+rev%10;
           count1++;
           rev=rev/10;
            System.out.println(rem1);
            
           }
           count2=count-count1;
         System.out.println("count difference="+count2);
      
 }}

                      

          