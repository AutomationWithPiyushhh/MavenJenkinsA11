package Demo;

import org.testng.annotations.Test;

public class Demo2 {
	
	@Test
	public void case1() {
		
		String name = System.getProperty("name");
		System.out.println("hey " + name);
	}
}
