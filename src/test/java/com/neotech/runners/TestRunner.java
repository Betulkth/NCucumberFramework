package com.neotech.runners;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(

		// TestNg ->xml file Cucumber -> TestRunner
		// Grouping, controlling, organizing

		// we can specify which features to run
		features = "src/test/resources/features/",

		// we can specify where the codes for the features are
		glue = "com.neotech.steps",

		// if true, it does not run the java functionality in the steps.
		// Only checks the feature files
		// and if all the steps there are implemented.

		// true -> browseri acmadan calistiriyor
		dryRun = false,

		monochrome = true,

		// I can define a tag or a combination of tags to run scenarios that have those
		// tags
		tags = "@smoke",

				plugin = {
						
					
						"pretty", 
						// Prints the run Gherkin scenario(s) steps to the console
						
						
						"html:target/cucumber-default-report.html",
						// Creates and saves a basic html report in the target folder 
						// Save html report locally in the following location(target)
						
						
						"json:target/cucumber.json",
						// stores all executed steps in a json file
						// Save json report locally in the following location (target)
						// We use this in pom.xml to generate advanced report 
						// to generate advanced report, we need to run the test from the pom.xml
						
						"rerun:target/failed.txt"
						// stores failed scenario in the following text file
						// to rerun this file, we need to create new runner specifically for running
						// Failed test runner. Check FailedRunner class
						
				
						}
)

public class TestRunner {

}
