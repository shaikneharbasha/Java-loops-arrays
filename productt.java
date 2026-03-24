 class Main
{
	public static void main(String args[])
	{
           product p1 =new product();
           p1.item="rice";
           p1.quantity=10;
           p1.price=23;
            double total=p1.carTotal();
            System.out.println(total);
             double discount=p1.cardiscount(total);
             System.out.println(discount-);
              p1.finaltotal(total,discount);
            
              
           }
 }
class product{
      String item;
      int quantity;
      int   price;
       double total;
       double carTotal(){
                        return quantity*price; 
                      } 
       double cardiscount(double d){
                               
                          return (10/d)*100;
                        }
       void finaltotal(double t,double d){
                             System.out.println(t-d);  
 }
      }