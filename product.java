class Sample
{
	public static void main(String args[])
	{
		Sample p=new Sample();
		p.name="pen";
		p.quantity=5;
		p.price=10;
                p.id=102;
		p.print();
		System.out.println("tax :"+p.Tax());
		System.out.println("final bill :"+p.Finall());

	}

	String name;
	int quantity;
	int price;
        int id;
	double tax;
	double finalprice;
         void print(){
            System.out.println(name+" "+quantity+" "+price+" "+id);
                }
	
	double Tax()
	{
		 tax=(18/(price*quantity))*100;
		return tax;
	}
	double Finall()
	{
		 finalprice=(price*quantity)+tax;
		return finalprice;
	}
}