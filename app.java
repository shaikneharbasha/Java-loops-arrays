class Main {
    public static void main(String[] args) {
        String s1="Chicken 65";
        String s2="Biryani";
        String s3="FishBiryani";
        String s4="WaterBottle";
        String s5="CoolDrink";
        String s6="iceCream";
        int p1=300;
        int p2=399;
        int p3=499;
        int p4=50;
        int p5=99;
        int p6=100;
        int q1=2,q2=4,q3=3,q4=2,q5=10,q6=20;
        int t1=p1*q1;
        int t2=p2*q2;
        int t3=p3*q3;
        int t4=p4*q4;
        int t5=p5*q5;
        int t6=p6*q6;
        int FinalTotal=t1+t2+t3+t4+t5+t6;
        double CGST=9.0/100*FinalTotal;
        double SGST=9.0/100*FinalTotal;
        double Tax=18.0/100*FinalTotal;
        double bill=FinalTotal+CGST+SGST+Tax;
        double Discount=15.0/100*bill;
        double Finalbill=bill-Discount;
         System.out.println("\t\t\t\t Bilal Family Restarent");
         System.out.println("\t\t\t\t Adress:KBHP street NO:6 Addagutta");
         System.out.println("\t\t\tPhn No:4567397834");
         System.out.println("\t\t\t-----------------------------------------");
         System.out.println("\t\t\titem        price   quantity    total");
         System.out.println("\t\t\t-----------------------------------------");
         System.out.println("\t\t\t" +s1+"\t"+p1+"\t"+q1+"\t"+t1);
         System.out.println("\t\t\t" +s2+"  \t"+p2+"\t"+q2+"\t"+t2);
         System.out.println("\t\t\t" +s3+"\t"+p3+"\t"+q3+"\t"+t3);
         System.out.println("\t\t\t" +s4+"\t"+p4+"\t"+q4+"\t"+t4);
         System.out.println("\t\t\t" +s5+"\t"+p5+"\t"+q5+"\t"+t5);
         System.out.println("\t\t\t" +s6+"\t"+p6+"\t"+q6+"\t"+t6);
         System.out.println("\t\t\t-----------------------------------------");
         System.out.println("\t\t\t"+"FinalTotal"+"\t\t\t"+FinalTotal);
         System.out.println("\t\t\t"+"CGST(9%)"+"\t\t\t"+CGST);
         System.out.println("\t\t\t"+"SGST(9%)"+"\t\t\t"+SGST);
         System.out.println("\t\t\t"+"Tax(18%)"+"\t\t\t"+Tax);
         System.out.println("\t\t\t-----------------------------------------");
         System.out.println("\t\t\t"+"FinalBill"+"\t\t\t"+Finalbill);
          String transaction="upi";
              double d,aftertransaction;
              
              if(transaction=="upi"){
                    d=10/100.0*Finalbill;
                     }
               else{
                       d=5/100.0*Finalbill;
                       }
                      aftertransaction=Finalbill-d;
                 System.out.println("\t"+" After Dicount FinalBill"+"\t\t\t"+aftertransaction);
                    
         System.out.println("\t\t\t-----------------------------------------");
          System.out.println("\t\t\t\t\tTHANK YOU FOR VISITING");
           System.out.println("\t\t\t \t\t\tVISIT AGAIN");
         
         
    }
         
             
}