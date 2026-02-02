package com.neotech.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BackgroundExample {

	@Given("PreconditionFirst")
	public void precondition_first() {
		
		System.out.println("PreconditionFirst");
	}

	@Given("PreconditionSecond")
	public void precondition_second() {
		
		System.out.println("PreconditionSecond");
	}

	@When("Test Step One")
	public void test_step_one() {
		
		System.out.println("Test Step One");
	}

	@When("Test Step Two")
	public void test_step_two() {
		
		System.out.println("Test Step Two");
	}

	@Then("Validation One")
	public void validation_one() {
		
		System.out.println("Validation One");
	}

	@Then("Validation Two")
	public void validation_two() {
		
		System.out.println("Validation Two");
	}
}