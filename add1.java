class Main{
public static void main(String[] args){
     int num=12345,rev=1,count=0,sum=0,copy=num,rem=0,rem1=0,count1=0,count2=0;

    while(num!=0){
       count++;
     rev=rev*10+(num%10);
     num=num/10;
      }
   while(copy!=0){
      count1++;
     rem=copy%10;
   while(rev!=0){
     count2++;
     rem1=rev%10;
      if(count1==count2){
       
     for(int i=1;i<=count/2 ;i++){
     
      sum=rem+rem1;
       System.out.println(sum);
     
       
      
       }}
       
     copy=copy/10;
      rev=rev/10;  
     }}
   }} 