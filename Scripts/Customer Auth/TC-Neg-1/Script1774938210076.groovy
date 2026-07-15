import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.testobject.*
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.model.FailureHandling

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.testobject.*
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.model.FailureHandling

// Test Data
def negativeScenarios = [
	[firstName: "", lastName: "Doe", mobile: "9876543210", otp: "123456", expectedError: "First Name is required"],
	[firstName: "John", lastName: "Doe", mobile: "abcd123", otp: "123456", expectedError: "Enter a valid 10-digit mobile number"],
	[firstName: "John", lastName: "Doe", mobile: "9876543210", otp: "", expectedError: "OTP required"],
	[firstName: "John", lastName: "Doe", mobile: "9876543210", otp: "654321", expectedError: "Invalid OTP"],
	[firstName: "Reva", lastName: "Rodge", mobile: "9876543210", otp: "123456", expectedError: "Lead already exists"]
]

// Loop
for (scenario in negativeScenarios) {

	WebUI.openBrowser('')
	WebUI.navigateToUrl("https://qa.jwl.scriptofi.io/mjp/auth/register")
	WebUI.maximizeWindow()

	// Fill form
	WebUI.setText(findTestObject('Object Repository/Customer auth/input_FirstName'), scenario.firstName)
	WebUI.setText(findTestObject('Object Repository/Customer auth/input_LastName'), scenario.lastName)
	WebUI.setText(findTestObject('Object Repository/Customer auth/input_MobileNumber'), scenario.mobile)

	WebUI.click(findTestObject('Object Repository/Customer auth/btn_Register'))

	// ---- OTP HANDLING (SAFE) ----
	TestObject otp0 = new TestObject()
	otp0.addProperty("id", ConditionType.EQUALS, "otp-0")

	boolean otpVisible = WebUI.waitForElementVisible(otp0, 5, FailureHandling.OPTIONAL)

	if (otpVisible) {

		println("OTP screen displayed")

		// Only enter OTP if provided
		if (scenario.otp != "") {

			for (int i = 0; i < scenario.otp.length(); i++) {

				TestObject otpField = new TestObject()
				otpField.addProperty("id", ConditionType.EQUALS, "otp-" + i)

				WebUI.waitForElementVisible(otpField, 5)
				WebUI.setText(otpField, scenario.otp[i])
			}
		}

	} else {
		println("OTP screen NOT displayed (validation case)")
	}

	// ---- VERIFY ERROR ----
	WebUI.waitForElementVisible(findTestObject('Object Repository/Customer auth/msg_Error'), 10)

	WebUI.verifyElementText(
		findTestObject('Object Repository/Customer auth/msg_Error'),
		scenario.expectedError
	)

	WebUI.takeScreenshot()
	WebUI.closeBrowser()
}

	// --- Verify Error Message ---
//	WebUI.waitForElementVisible(findTestObject('Object Repository/Customer auth/msg_Error'), 10)

//	WebUI.verifyElementText(
	//	findTestObject('Object Repository/Customer auth/msg_Error'),
		//scenario.expectedError
	//)

	//WebUI.takeScreenshot()

//	WebUI.closeBrowser()
