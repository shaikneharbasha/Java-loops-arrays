class Main{
  public static void main(String args[]){
 int  num=123 ,count=0,rem=0,rev=0,count1=0,rem1=0,rem2=0,sum=0,count3=0;
 int copy=num;
      while(num!=0){
       count++;
       rem=num%10;
       rev=rev*10+rem; 
       num=num/10;
        }
  //  System.out.println( rev);
    while(copy!=0){
    while(rev!=0){
    count1++;
     
    if(count==count1){
   
     for(int i=1;i<=count/2+count%2;i++){
     for(int j=1;j<=count1/2+count1%2;j++){
     if(i==j){
     rem1=rev%10 ;
     rem2=copy%10;
   if(count%2==1&&i==(count1/2+1)){
      System.out.println(rem1);}
     else{
   System.out.println(rem1+rem2);}
     copy=copy/10;
     rev=rev/10;




 
    
     
    }}} break;
}}break;}

      
       }}
  
