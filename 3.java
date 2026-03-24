class Main {
  public static void main(String args[]){
         int x;
         for( x=1;x<=1000;x++){
           int num=x,count=0,rem=0;
           double res=0;
           int copy=num;
           int copy1=num;
           while(num!=0){
           num=num/10;
           count++;
           }
           while(copy!=0){
           rem=copy%10;
           res=res+(Math.pow(rem,count));
            //int res1=(int)(res);
           copy=copy/10;
           }
           if(res==copy1){
           System.out.println(res);


 
           }
  }
}
}
          
        