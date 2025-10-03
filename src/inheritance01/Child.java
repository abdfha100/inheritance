package inheritance01;

import org.testng.annotations.Test;

public class Child extends Parent {
	
	
	@Test
	public void testRun() {
		int a=3;
		Child2 ch2 = new Child2(a); //constructor
		
		doThis(); //parent class
		
		System.out.println(ch2.increment());
		System.out.println(ch2.decrement());
		
		System.out.println(ch2.multiplyTwo());
		System.out.println(ch2.multiplyThree());
	}
	
}
