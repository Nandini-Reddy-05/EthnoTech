class uber
{
	void booking()
	{
		System.out.println("Bookings....");
	}
}
class car extends uber
{
	void booking()
	{
		int cost=100;
		System.out.println("Booked for 2 kms and rupees..."+cost);
	}
}
class bike extends uber
{
	void booking()
	{
		int cost=300;
		System.out.println("Booked for 1 kms and rupees..."+cost);
	}
}
class Auto extends uber
{
	void booking()
	{
		int cost=150;
		System.out.println("Booked for 500ms and rupees..."+cost);
	}
}
class polymorphism
{
	public static void main(String args[])
	{
		uber Uber = new uber();
		car Car = new car();
		bike Bike = new  bike();
		Auto auto = new Auto();
		Uber.booking();
		Car.booking();
		Bike.booking();
		auto.booking();
	}
}