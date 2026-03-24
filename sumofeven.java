class Main{
  public static void main(String args[]){
    int num=123458,var=0,digit=0;
     while(num!=0)
     {
      var=num%10;
       
     if(var%2==0){
    
      System.out.println(var);
        digit=var + digit;

        }
        
     num=num/10; 
        
      	

      }
      System.out.println("Sum of even digits="+digit);
}   }