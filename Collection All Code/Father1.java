class Father1
{
	public void m1()
	{
		System.out.println("Hello from Father");
	}
	public abstract void m2();
}
class child extends Father1
{
	public void m2()
	{
		System.out.println("Hello from child");
	}
}
class child2 extends Father1
{
	public void m2()
	{
		System.out.println("Hello from child2");
	}
}