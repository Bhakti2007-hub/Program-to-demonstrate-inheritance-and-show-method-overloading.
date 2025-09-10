class Student
{
	int fees;
	public void get()
	{
		System.out.println("******Fess******");
	}
}
public class ITStudent extends Student
{
	int Itera=200;
	public void display()
	{
		System.out.println("********The Display Fees********");
	}
	public static void main(String args[])
	{
		ITStudent i=new ITStudent();

		i.fees=24000;
		i.get();
		System.out.println("Fees are  "+i.fees);
		i.display();
		System.out.println("Itera Fees  "+i.Itera);
		int total=i.fees+i.Itera;
		System.out.println("******Total******");
		System.out.println("Total Fess are  "+total);
			
	}
	
}