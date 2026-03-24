class Main{
  public static void main(String args[]){
    int num=145 ,sum=0,rem=0;

while(num>0){
   rem=num%10;
int fact=1;
int p=rem;
 for( p=rem;rem>=1;rem--){
     
   fact=fact*rem;
    //System.out.println(fact);
       }
   sum=sum+fact;
 System.out.println(sum);

    num=num/10;
  }
  System.out.println(sum);
  }}
    