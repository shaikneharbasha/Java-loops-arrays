class Main{
  public static void main(String args[]){
   for(int i=121;i<=1000;i++){
  int num=i,rev=0,copy=num;
    while(num!=0){
     rev=rev*10+(num%10);
      num=num/10;
   //System.out.println(rev);

     }
 
            if(rev==copy){
                 int count=0,n=copy,x;
                 for( x=1;x<=n;x++){
                   if(n%x==0)
                     count++;
                        }
                        if(count==2)
                         System.out.println(n+"palindromic prime");
                    }}
   }
}
     
   
