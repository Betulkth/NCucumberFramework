package com.neotech.steps;

import com.neotech.pages.LambdaRegisterPage;
import com.neotech.utils.CommonMethods;

public class LambdaRegisterTest extends CommonMethods {

	public static void main(String[] args) {

		setUp();

		LambdaRegisterPage register = new LambdaRegisterPage();

		sendText(register.emailBox, "test@gmail.com");
		wait(1);

		sendText(register.passwordBox, "1234test");
		wait(1);

		click(register.loginBtn);

		wait(3);
		tearDown();

	}

}
