@FunctionalInterface
interface Addition
{
	int addition(int num1,int num2);
}

class  InterfaceExample1
{
public static void main(String[] args)
 {
	Addition obj=new Addition(){
		@Override
		public int addition (int num1,int num2)
		{
			return num1+num2;
		}
	};
	System.out.println("Addition:"+obj.addition(10,20));
}
}