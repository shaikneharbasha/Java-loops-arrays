import java.util.Scanner;
class Main{
     public static void main(String args[]){
      System.out.println("Enter the Month Number");
          Scanner sc=new Scanner(System.in);
               int ch=sc.nextInt();
      switch(ch){
          case 1:{
            System.out.println(" january-31Days"); 
                  }
              break;
          case 2:{
            System.out.println("febrauray-28 or 29Days");
                }
               break;
          case 3:{
            System.out.println("march-31Days");
                }
               break;
          case 4:{
            System.out.println("April-30Days");
                } break;
          case 5:{
            System.out.println("May-31Days");
                  } break;
          case 6:{
            System.out.println("June-30Days");
                } break;
          case 7:{
            System.out.println("July-31Days");
                  } break;
           case 8:{
            System.out.println("August-31Days");
                  } break;
            case 9:{
            System.out.println("September-30Days");
                  } break;
             case 10:{
            System.out.println("October-31Days");
                  } break;
             case 11:{
            System.out.println("November-Days");
                  } break;
             case 12:{
            System.out.println("December-Days");
                  } break;


           default:{
              System.out.println("invalid "+"\n"+"For Month and Days Click between 1 to 12");
                   break;
               }} 
                   }}