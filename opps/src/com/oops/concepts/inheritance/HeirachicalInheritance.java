package com.oops.concepts.inheritance;


//  HeirachicalInheritance is possible in java

class A{
	
	void m1() {
		System.out.println("m1 -A method");
	}
}
class B extends A{
	
	void m2() {
		System.out.println("m2 -B method");
	}
}

class C extends A{
	
	void m3() {
		System.out.println("m3 -c method");
	}
}

class D extends B{
	void m4() {
		System.out.println("m4-d method");
	}
}

class E extends B{
	void m5() {
		System.out.println("m5-E method");
	}
}
class F extends C{
	void m6() {
		System.out.println("m6-F method");
	}
}
class G extends C{
	void m7() {
		System.out.println("m7-G method");
	}
}
public class HeirachicalInheritance {

	public static void main(String[] args) {
		A a = new A();
		a.m1();
		//a.m2();-----> error
		System.out.println();
		
		B b = new B();
		b.m1();
		b.m2();
		//b.m3();----->error
		System.out.println();
		C c =new C();
		c.m1();
		c.m3();
		
		System.out.println();
		 D d =new D();
		 d.m1();
		 d.m2();
		 d.m4();
		 
		 System.out.println();
		 E e = new E();
		 e.m1();
		 e.m2();
		 e.m5();
		 System.out.println();
		 
		 F f = new F();
		 f.m1();
		 f.m3();
		 f.m6();
		 
		 System.out.println();
		 G g = new G();
		 g.m1();
		 g.m3();
		 g.m7();
	}

}
