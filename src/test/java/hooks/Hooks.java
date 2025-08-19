package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import testBase.BaseClass;

public class Hooks {
	 @Before
	    public void setUp() {
	        BaseClass.initDriver();
	        BaseClass.driver.get("https://www.saucedemo.com/v1/");
	    }

	    @After
	    public void tearDown() {
	        BaseClass.quitDriver();
	    }

}
