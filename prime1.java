class Main{
  public static void main(String args[]){
long num=123456745,rem=0;
  while(num!=0){
   rem=num%10;
   if(rem==2||rem==3||rem==5||rem==7){
    System.out.println(rem+"=prime");}
     num=num/10;
    }}}