class Main{
public static void main(String args[]){
    int num=2567834,count=0,g=0;
     while(num!=0) 
        {
      g=num%10;
      num=num/10;
       count++;
       }
  System.out.println(count);
}}