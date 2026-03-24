class Main
{
   public static void main(String[] args)
     {
        String s="hi good morning";
         s.toUpperCase();
         System.out.println(System.identityHashCode(s));
         
         System.out.println(s);
        s=s.toUpperCase();
          System.out.println(System.identityHashCode(s));

         System.out.println(s);
      }
}

        