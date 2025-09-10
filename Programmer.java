class Employee
{
	int salary;
	public void Emp()
	{
		System.out.println("******Salary*******"); 
	}
}
public class Programmer extends Employee
{
	int bonus=5312;
	public void Pog()
	{
		System.out.println("******BONUS******");
	}
	public void Total()
	{
		System.out.println("******Total******");
	}
	public static void main(String args[])
	{
		Programmer p=new Programmer();
		p.salary=80000;
		p.Emp();
		System.out.println("Salary is  "+p.salary);
		System.out.println("  ");
		p.Pog();
		System.out.println("Bonus is  "+p.bonus);
		System.out.println("  ");
		p.Total();
		p.salary+p.bonus;
		System.out.println("Total is  "+t);
	}

}