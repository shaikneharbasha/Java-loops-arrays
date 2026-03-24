class Main{
 public static void main(String args[]){
int num=4567,count=0,var=0; 
 while(num!=0)
 {
   var=num%10;
  
   
   if(var%2==0){
  System.out.println(var);
       
 count++;
}	
     num=num/10;   
}
  System.out.println("there are even numbers ");
   
 System.out.println("count="+count);
     }}
