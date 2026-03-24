class Main{
  public static void main(String args[]){
    int num=122222345,var=0,digit=0;
     while(num!=0)
     {
      var=num%10;
     if(var%2!=0){
       digit=digit+var;
        
      
        }
        
     num=num/10; 
        
      	

      }
     System.out.println("sum of odd digits="+digit);
     
}   }