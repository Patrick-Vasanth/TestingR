package org.stepdefinition;

import org.base.BaseClass;

import io.cucumber.java.Before;

public class HooksClass extends BaseClass {

	
	@Before
	public void setUp() {
		browserLaunch(getValueFromProperty("browserName"));
		urlLaunch(getValueFromProperty("url1"));
		implicitWait(10);
	}
}
