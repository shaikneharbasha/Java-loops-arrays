class Main{
  public static void main(String args[]){
   int x,y=0;
   for(x=1;x<=100;x++){
   int num=x,count=0;
   for(y=2;y<num;y++){
      if(num%y ==0){
       count++;
        }
      }
     
     if(count==0){
     System.out.println(num);
     }
}
}
}
      

  