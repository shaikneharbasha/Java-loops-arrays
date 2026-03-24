 class Main
{
	public static void main(String []args){
       char[] ch=new char[]{'a','c','A','F','R','e','I'};
             for(int x=0;x<ch.length;x++){
            char a=ch[x];
            if(a=='a'||a=='e'||a=='i'||a=='o'||a=='u'||a=='A'||a=='E'||a=='I'||a=='O'||a=='U'){
             if(a>='A'&&a<='Z'){
                char b=(char)(a+32);
                System.out.println(b);
                  }
              else{
                  char d=(char)(a-32);
                  System.out.println(d);
                   }}
      }}}
                
         