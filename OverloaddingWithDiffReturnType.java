public class OverloaddingWithDiffReturnType
{
	public void add()//return type void
	{
		int a=20;
		int b=100;
		int c= a+b;
		System.out.println("Addition "+c);
		
	}
	public int add(int a,int b)//return type int
	{
		return a+b;
	}
	public float add(float a,float b)
	{
		return a+b;
	}
	public double add(double a, double b)
	{
		return a+b;
	}
	public static void main(String args[])
	{
		OverloaddingWithDiffReturnType a=new  OverloaddingWithDiffReturnType();
		a.add();
		System.out.println("Addition "+a.add(20,3));
		System.out.println("Addition "+a.add(20.3f,3.20f));
		System.out.println("Addition "+a.add(20.36,3.201));
	}

}