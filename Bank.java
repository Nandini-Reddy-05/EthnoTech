class Bank
{
	 String acchn="nandu";
	int bid=1;
	int amount=1000;
}
class info extends Bank
{
	int withdraw=0;
	void withdraw(int withdraw)
	{
		withdraw=amount-withdraw;
	}
	void display()
	{
		System.out.println("acchn"+acchn);
		System.out.println("bid"+bid);
		System.out.println("amount"+amount);
		System.out.println("withdraw"+withdraw);
	}
	public static void main(String[] args)
	{
		info obj = new info();
		obj.withdraw(100);
		obj.display();
	}
}
		
		
		
	
	