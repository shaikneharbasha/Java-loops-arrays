
 class Main
{
	public static void main(String args[])
	{
      int num=123456;
    for(int i=1;i<=9;i++){
       int temp=num;
       boolean found=false;
      while(temp!=0){
        int rem=temp%10;
           if(rem==i){
             found=true;
               break;
               }
               temp=temp/10;
                 }
           if(!found){
               System.out.println(i+" ");
                      }
             }
          }
   }    
        
	
    