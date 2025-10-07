class Father
{
	 void carrer()
	{
		System.out.println("Classical Singer");
	}
}
class childRamesh extends Father
{
	public void carrer()
	{
    	System.out.println("Pop Singer");
	}
}
class childSuresh extends Father
{
                                 
}
class MethodOverExample1
{
public static void main(String[] args) 
{
	Father obj1=new childRamesh();
	obj1.carrer();

	Father obj2=new childSuresh();
	obj2.carrer();
   }
}