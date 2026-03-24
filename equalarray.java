class Main
{
 public static void main(String[] args)
{
   int[] a=new int[]{10,20,30};
    int[] b=new int[]{10,20,30};
        int count=0;
    if(a.length==b.length){

  for(int i=0;i<a.length;i++)
  {
           if(a[i]==b[i]){
             count++;
                        } }   }   
           if(count==a.length)       
          System.out.println("Two arrays are Equal");
          else
             System.out.println("Two arrays are not  Equal");
  
}
}