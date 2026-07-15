package custom

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import org.openqa.selenium.Keys
//import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType

import internal.GlobalVariable

public class Datadrivenmjp {


	@Keyword
	def login(String email, String password) {

		WebUI.openBrowser("https://qa.jwl.scriptofi.io/mjp/auth/login")
		WebUI.click(findTestObject('Object Repository/Customer auth/tabemail'))

		WebUI.setText(findTestObject('Object Repository/email'), email)

		WebUI.setText(findTestObject('Object Repository/ordertestcases/password'), password)

		WebUI.click(findTestObject('Customer auth/loginsubmit'))
	}

	@Keyword
	def selectPlan(String planName) {

		TestObject dropdown = new TestObject()

		dropdown.addProperty(
				"xpath",
				ConditionType.EQUALS,
				"//input[@role='combobox']"
				)

		WebUI.click(dropdown)

		WebUI.sendKeys(dropdown, planName)

		WebUI.sendKeys(dropdown, Keys.chord(Keys.ENTER))
	}

	@Keyword
	def amount(String amount){

		WebUI.setText(
				findTestObject('Object Repository/Mjpplanbuy/amount'),
				amount
				)
	}
	@Keyword
	def month(String month){

		WebUI.setText(
				findTestObject('Object Repository/Mjpplanbuy/month'),
				month
				)
	}

	@Keyword
	def reference(String ref){

		TestObject radio = new TestObject()

		radio.addProperty(
				"xpath",ConditionType.EQUALS,"//input[@value='"+ref+"']"
				)

		WebUI.click(radio)

		WebUI.click(findTestObject('Mjpplanbuy/nextbtn'))

		WebUI.click(findTestObject('Mjpplanbuy/nextbtn2'))
	}

	@Keyword
	def payment(String mobile){

		WebUI.setText(
				findTestObject('ordertestcases/razorpay_mobile'),
				mobile
				)
	}
}
