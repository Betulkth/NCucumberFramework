package com.neotech.steps;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DataTableSteps {

	@When("I login to the HRM website")
	public void i_login_to_the_hrm_website() {

		System.out.println("I am login in");
	}

	@When("I want to add Employees")
	public void i_want_to_add_employees(DataTable employees) {
		// Write code here that turns the phrase above into concrete actions
		// For automatic transformation, change DataTable to one of
		// E, List<E>, List<List<E>>, List<Map<K,V>>, Map<K,V> or
		// Map<K, List<V>>. E,K,V must be a String, Integer, Float,
		// Double, Byte, Short, Long, BigInteger or BigDecimal.
		//
		// For other transformations you can register a DataTableType.

		/*
		 * | FirstName| MiddleName| LastName | | Betul | M | Karatas | | Asli | A |
		 * Albayrak | | Max | A | Taylor |
		 */

		// List of Maps:
		/*
		 * Map<String, String> map1 = new HashMap<>(); map1.put("FirstName", "Betul");
		 * map1.put("MiddleName", "M"); map1.put("LastName", "Karatas");
		 * 
		 * Map<String, String> map2 = new HashMap<>(); map1.put("FirstName", "Max");
		 * map1.put("MiddleName", "Aaron"); map1.put("LastName", "Taylor");
		 * 
		 * List<Map<String, String>> list = new ArrayList<>(); list.add(map1);
		 * list.add(map2);
		 */
		List<Map<String, String>> employeesList = employees.asMaps();

		for (Map<String, String> employee : employeesList) {

			System.out.println(employee);
//			System.out.println("First name: " + employee.get("FirstName"));
//			System.out.println("Last name: " + employee.get("LastName"));
//			System.out.println("Middle name: " + employee.get("MiddleName"));

		}

	}

	@Then("I validate employee is added")
	public void i_validate_employee_is_added() {

		System.out.println("Validate the employee is added");
	}
}
