package testRunner;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;

import base.BaseClass;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features= {"features/dashboard.feature"},
		
		//dryRun =true,
		glue="steps",
		snippets=CucumberOptions.SnippetType.CAMELCASE,
		monochrome = true
		
		)

public class TestRunner extends BaseClass {
	
	@BeforeClass
	
	public static void StartUp() {
	
		browserLaunch();
	       maximize();
	      driver.get(" https://d2lnogjljtwji7.cloudfront.net/login");	
	}
	
	@AfterClass
	
	public static void after() {
		//quit(); 
	}

}
