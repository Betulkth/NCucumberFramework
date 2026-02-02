package com.neotech.practice;

public class Recap {

	/* Given - And -> Background
	 * When - And  -> Scenario
	 * Then         -> Assertion, en son Then ile bitmesi gerekiyor.
	 * 
	 * What is differences between Background and @Before And @After Methods
	 * in the Hooks?
	 * 
	 *  Background only works in that feature.
	 *  Before&After Methods works for all the features.
	 *  
	 *  Feature and Steps name does not have to be match.
	 * 
	 *  Data Driven Test:
	 *  
	 *  Scenario Outline used for multiple data, similar to dataProvider
	 *
	 *  DataTable used for run the multiple data at one step.
	 *  
	 *  Runner Class for run one or all the features.
	 *  features = "src/test/resources/features/
	 *  features = "src/test/resources/features/AddEmployee.feature",
	 *  
	 * dryRun = true -> only checks missing steps
	 * dryRun = false -> checks the functioanality
	 * 
	 * tags -> groups in TestNG
	 * tags = @dataTable AND/OR @resgression seklinde multiple olabilir
	 *
	 */
}
