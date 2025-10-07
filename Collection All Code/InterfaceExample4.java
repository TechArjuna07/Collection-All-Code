interface Parent{
	String str="Helllo world";
}
interface Child extends Parent{
	String str="hello java";
	public static void m1(){
		System.out.print(str);
	}
}
class InterfaceExample4
{
     public static void main(String[] args) {
     	Child.m1();
     }
}