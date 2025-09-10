import java.util.*;
class Sem1
{
	int s1,s2,s3;
	void display()
	{
		System.out.println("Semester 1");
	}
}
public class Sem2 extends Sem1
{
	int s4,s5,s6;
	void dis()
	{
		System.out.println("Semester 2");
	}
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		Sem2 s = new Sem2();
		s.display();
		System.out.println("Enter Mraks");
		s.s1=sc.nextInt();
		System.out.println("Enter Mraks");
		s.s2=sc.nextInt();
		System.out.println("Enter Mraks");
		s.s3=sc.nextInt();
		s.dis();
		System.out.println("Enter Mraks");
		s.s4=sc.nextInt();
		System.out.println("Enter Mraks");
		s.s5=sc.nextInt();
		System.out.println("Enter Mraks");
		s.s6=sc.nextInt();
		int total=s.s1+s.s2+s.s3+s.s4+s.s5+s.s6;
		System.out.println("Total "+total);
		int avg=(s.s1+s.s2+s.s3+s.s4+s.s5+s.s6)/6;
		System.out.println("Average "+avg);

	}
	
}