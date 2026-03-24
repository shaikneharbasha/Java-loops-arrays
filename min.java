class Main{
  public static void main(String args[]){
 int  num=7508,temp=9,rem=0;
     while(num!=0){
       rem=num%10;
         
        if(temp>rem){
          temp=rem;
            }
          num=num/10;
         }
   System.out.println(temp);}} 