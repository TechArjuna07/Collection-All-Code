interface Parent{
	String str="HELLLO WORLD";
}
interface Child extends Parent{
	public static void m1();
	System.out.println(str);
}
class InterfaceExample3
{
    public static void main(String[] args) {
    	Child.m1();
    }
}