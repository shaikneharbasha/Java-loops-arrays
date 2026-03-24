 class Main
{
	public static void main(String args[])
	{
           Demo d1=new Demo();
            d1.m1(9,8);
            d1.m1();
         }
}
 class Demo{
          void m1(int num1, int num2){
                     System.out.println(num1+num2);
                   }
            void m1(){
                     System.out.println("Hi");
                    }
   }