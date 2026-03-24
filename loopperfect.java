class Main{
  public static void main(String args[]){
     int num=9423,v=0;
     while(num!=0)
     {
      v=num%10;
      double res=Math.sqrt(v);
      int perfect=(int)(res);
         if(res==perfect){
          System.out.println(+v+" is a perfect square");
           }
           num=num/10;
           }}}
           