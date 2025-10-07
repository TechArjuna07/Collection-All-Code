import java.util.Scanner;
public class Calculator//Using swich case
{
	public static void main(String[] args) 
	{
		String yn;
	   do
	   {
	   	Scanner sc=new Scanner(System.in);
	   System.out.println("Enter The  First Number ");
	   int num1=sc.nextInt();
	   System.out.println("Enter The Second Number");
	   int num2=sc.nextInt();
	   System.out.println("Enter The Symbol(+,-,*,/)");
	   String sym=sc.next();
	   	int res;
	   	switch (sym) 
	   	{
	   		case "+":res=num1+num2;
	   			System.out.println("Addition is "+res);
	   			break;
	   	
	   	
	   		case "-":res=num1-num2;
	   			System.out.println("Subtraction is "+res);
	   			break;
	   	
	   	
	   		case "*":res=num1*num2;
	   			System.out.println("Multiplication is "+res);
	   			break;
	   	
	   	
	   		case "/":res=num1-num2;
	   			System.out.println("Division is "+res);
	   			break;
	   	
	   	
	   		default:
	   			System.out.println("Invalid Symbol");
	   			break;
	   	}
	   	System.out.println("Du U Want To Continue(Press y For Yes And n For No)");
	   	yn=sc.next();

	   }while(yn.equals("y")||yn.equals("Y"));
	}
}