class Main
{
	public static void main(String args[])
	{
         int[] a=new int[]{10,20,30,40,50,60,70,80,90,100,30,10,25,56,30};//first occurance
          int search=30;
 
      for(int x=0;x<a.length;x++){
        if(search==a[x]){
       for(int j=x;j<a.length-1;j++){
           a[j]=a[j+1];
           }
           a[a.length-1]=0;
            break;
         }

          }
       for(int temp:a)
       System.out.println(temp);
  }
 }