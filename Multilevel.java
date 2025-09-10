class Animal
{
	void voice()
	{
		System.out.println("Voice");
	}
}
public class Dog extends Animal
{
	void bark()
	{
		System.out.println("Barking");
	}
}
public class Puppy extends Dog
{
	void cutie()
	{
		System.out.println("Cutie Barking");
	}
}
public Multilevel
{
	public static void main(String args[])
	{
		Puppy p= new Puppy();
		p.voice;
		p.bark;
		p.cutie;
	}
	
}