class Parent
{
	public static void marriage()
	{
		System.out.println("SUSHILA");
	}
}
class Child extends Parent
{
	public static void marriage()
	{
		System.out.println("SHILA");
	}
}
   // class Child2 extends Parent
   // {
   // 	public static void marriage()
   // 	{
   // 		System.out.println("hello");
   // 	}
   // }

class MethodOverExample3
{
   public static void main(String[] args) 
   {
   	parent obj= new Child();
   	obj.marriage();
    
   }
}