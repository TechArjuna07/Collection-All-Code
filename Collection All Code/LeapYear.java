public class LeapYear
{
	public static void main(String[] args) 
	{
	 int Year=2016;
	 if ((Year%400==0)||(Year%4==0 && Year%100!=0))
	 {
	 	System.out.println("no is LeapYear");
	 } 
	 else
	 {
	 	System.out.println("no is not LeapYear");
	 }
	}
}