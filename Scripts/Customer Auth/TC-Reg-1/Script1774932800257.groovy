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

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject


// Define variables for data-driven testing
String firstName = "John"
String lastName = "Doe"
String mobileNum = "9876543210"
String url = "https://qa.jwl.scriptofi.io/mjp/auth/register"
String otp = "123456"
String[] otpChars = otp.split("")


WebUI.openBrowser('')
WebUI.maximizeWindow()
WebUI.navigateToUrl(url)

// Select Mobile Tab if not active by default
WebUI.click(findTestObject('Object Repository/Customer auth/Mobiletab'))

// Fill Registration Details
WebUI.setText(findTestObject('Object Repository/Customer auth/input_FirstName'), firstName)
WebUI.setText(findTestObject('Object Repository/Customer auth/input_LastName'), lastName)
WebUI.setText(findTestObject('Object Repository/Customer auth/input_MobileNumber'), mobileNum)

// Click Register
WebUI.click(findTestObject('Object Repository/Customer auth/btn_Register'))
def selectors = [
	"div.flex.justify-start.items-center > input:first-child",
	"div.flex.justify-start.items-center > input:nth-of-type(2)",
	"div.flex.justify-start.items-center > input:nth-of-type(3)",
	"div.flex.justify-start.items-center > input:nth-of-type(4)",
	"div.flex.justify-start.items-center > input:nth-of-type(5)",
	"div.flex.justify-start.items-center > input:nth-of-type(6)"
]

// Loop to fill each OTP box
for (int i = 0; i < selectors.size(); i++) {
	TestObject otpBox = new TestObject("otpBox" + i)
	otpBox.addProperty("css", ConditionType.EQUALS, selectors[i])
	WebUI.setText(otpBox, otpChars[i])
}

// Enable WhatsApp Communication (Checkbox)
//if (!WebUI.verifyElementChecked(findTestObject('Object Repository/Registration/chk_WhatsApp'), 2, com.kms.katalon.core.model.FailureHandling.OPTIONAL)) {
//	WebUI.check(findTestObject('Object Repository/Registration/chk_WhatsApp'))




// Verification
//WebUI.verifyElementPresent(findTestObject('Object Repository/Registration/msg_RegistrationSuccess'), 5)

WebUI.closeBrowser()