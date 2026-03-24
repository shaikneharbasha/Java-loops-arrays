class Main
{
	public static void main(String args[])
	{
           
        int[] a=new int[]{10,20,30,10,25,5,6};
             int count;
             for(int i=0;i<a.length;i++){
                count=0;
          for(int x=0;x<a.length;x++){
               if(a[x ]> a[i]){
                    count++;
                 } 
                }
                 if(count==0){
           System.out.println(a[i]);
                  
              }

                if(count==1){
           System.out.println(a[i]);
                  
              }
        }}
 }
              

        