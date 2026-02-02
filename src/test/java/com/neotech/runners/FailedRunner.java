package com.neotech.runners;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(

		features = "@target/failed.txt",
		glue = "com.neotech.steps",
		
		plugin = { "rerun:target/failed.txt" }
		// if you dont want to see the passing ones, you can command out this plugin
		// that means only update with failed ones and if there is no failure
		// then clean it.
		// rerun only for failing test.
		// it depends on you to test all the tests again or only failed ones.
		// tum testleri yeniden calistirip o sekilde rapor vermek istersen plugin i commandlemelisin.
		
)

public class FailedRunner {

}
