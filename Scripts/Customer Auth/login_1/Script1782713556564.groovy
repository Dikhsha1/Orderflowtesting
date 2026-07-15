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

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable
import com.kms.katalon.core.testdata.TestDataFactory


// Load CSV data

def data = TestDataFactory.findTestData('Data Files/multiplelogin')


// Loop all users

for(int row = 1; row <= data.getRowNumbers(); row++) {


	String email = data.getValue('Email', row)

	String otp = data.getValue('OTP', row)


	WebUI.openBrowser(
		'https://qa.jwl.scriptofi.io/mjp/auth/login'
	)


	// Email
WebUI.click(findTestObject('Object Repository/Customer auth/tabemail'))
WebUI.click(findTestObject('Object Repository/Customer auth/emailset'))
	WebUI.sendKeys(
		findTestObject('Object Repository/Customer auth/emailset'),
		email
	)
	
	WebUI.click(
		findTestObject('Object Repository/Customer auth/loginsubmit')
		
	)


	// OTP

	WebUI.sendKeys(
		findTestObject('Object Repository/Customer auth/loginotp1'),
		otp[0]
	)

	WebUI.sendKeys(
		findTestObject('Object Repository/Customer auth/loginotp2'),
		otp[1]
	)

	WebUI.sendKeys(
		findTestObject('Object Repository/Customer auth/loginotp3'),
		otp[2]
	)

	WebUI.sendKeys(
		findTestObject('Object Repository/Customer auth/loginotp4'),
		otp[3]
	)

	WebUI.sendKeys(
		findTestObject('Object Repository/Customer auth/loginotp5'),
		otp[4]
	)

	WebUI.sendKeys(
		findTestObject('Object Repository/Customer auth/loginotp6'),
		otp[5]
	)

	//SAME BUTTON - LOGIN
	
	//WebUI.waitForElementClickable(
	//	findTestObject('Object Repository/Customer auth/loginsubmit'),
	//	10
	//)
	
	
	WebUI.click(
		findTestObject('Object Repository/Customer auth/verifylogin')
	)
	
	// OPEN SIDEBAR
	
	WebUI.click(
		findTestObject('Object Repository/Customer auth/infoicon')
	)
	
	
	WebUI.delay(2)
	
// Scroll sidebar

WebUI.executeJavaScript(
"""
let sidebar = document.querySelector('.menu-scroll');
sidebar.scrollTop = sidebar.scrollHeight;
""",
null
)
//logout
WebUI.click(findTestObject('Object Repository/Customer auth/logout'))

WebUI.closeBrowser()
}

