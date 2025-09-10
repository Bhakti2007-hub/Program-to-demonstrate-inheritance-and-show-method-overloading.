public class OverloadingwithSameReturnType
{
	public int add(int a,int b)
	{
		return a+b;
	}
	public int add(int a,int b,int c)
	{
		return a+b+c;
	}
	public static void main(String args[])
	{
		OverloadingwithSameReturnType o= new OverloadingwithSameReturnType();
		System.out.println("Addition: "+o.add(20,3,1));
		System.out.println("Addition: "+o.add(20,3));	
	}
}