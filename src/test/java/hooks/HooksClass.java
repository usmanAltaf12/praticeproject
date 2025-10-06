package hooks;

import io.cucumber.java.Before;

public class HooksClass {

	
	
	
	@Before(order=1)//also can put tags ("smoke")
	public void beforeHooks() {
		
	}
	@Before(order=2)
	public void beforeHookstwo() {
		
	}
}
