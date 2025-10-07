class Parent{
	public void marriage()
	{
		System.out.println("SUSHILA");
	}
}
class child extends Parent
{
	public void marriage()
	{
		System.out.println("SHILA");
	}
}
class MethodOverExample2
{
public static void main(String[] args) 
{
	Parent obj =new child();
	obj.marriage();
}
}