class Main
{
	public static void main(String args[])
	{
          int j=0;
             
        int[] a=new int[]{10,20,30,40,50,60,70,80,90,100};
        int[] b=new int[a.length];
        for(int i=0;i<a.length;i++){
           if(i%2==0){
      
             b[j]=a[i];
            j++;
            }
            }
          for(j=0;j<b.length;j++){
            System.out.println(b[j]);
          }
        }}
       
            
