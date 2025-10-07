class Parent
{
  abstract void m1();
  abstract void m2();
}
class child extends Parent
{
  abstract void m3();
}
class SubChild1 extends child
{
   m1()
   {
   	System.out.println("Hello from m1()");
   }
   m2()
   {
   	System.out.println("Hello from m2");
   }
   m3()
   {
   	System.out.println("Hello from m3()");
   }
}
class SubChild2 extends child
{

}
class GrandChild extends child
{

}
class Absrtaction1
{

}