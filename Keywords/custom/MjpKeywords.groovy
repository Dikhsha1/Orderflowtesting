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

public class MjpKeywords {


	@Keyword
	def login() {


		WebUI.openBrowser('https://qa.jwl.scriptofi.io/mjp/auth/login')
		WebUI.click(findTestObject('Object Repository/Customer auth/tabemail'))
		WebUI.click(findTestObject('Object Repository/Customer auth/emailset'))
		WebUI.sendKeys(findTestObject('Object Repository/Customer auth/emailset'),'rabi@yopmail.com')
		WebUI.click(findTestObject('Object Repository/ordertestcases/Radiobtn'))
		WebUI.sendKeys(findTestObject('Object Repository/ordertestcases/password'),'Test@1234')
		WebUI.click(findTestObject('Object Repository/Customer auth/loginsubmit'))
	}

	@Keyword
	def openMJPMenu() {
		WebUI.click(findTestObject('Object Repository/Mjpplanbuy/Myjewelplanmenu'))
	}

	@Keyword
	def selectPlan() {
		TestObject dropdown = new TestObject()
		dropdown.addProperty("xpath", ConditionType.EQUALS, "//input[@role='combobox']")

		WebUI.click(dropdown)
		WebUI.sendKeys(dropdown, "Mjp diamond plan")
		WebUI.sendKeys(dropdown, Keys.chord(Keys.ENTER))
	}

	@Keyword
	def amount(){

		WebUI.click(findTestObject('Object Repository/Mjpplanbuy/amount'))
		WebUI.sendKeys(findTestObject('Object Repository/Mjpplanbuy/amount'),'3000')
	}



	@Keyword
	def month() {
		WebUI.sendKeys(findTestObject('Object Repository/Mjpplanbuy/month'), '3')
	}

	@Keyword
	def paymentcycle() {
		
			TestObject paymentCycle = new TestObject("paymentCycle")
			paymentCycle.addProperty(
				"xpath",
				ConditionType.EQUALS,
				"/html/body/div[2]/div/div/div[1]/div/div[2]/div/form/div[1]/div[4]/div/div/div/div[1]/div[2]/input"
			)
		
			// Wait until the dropdown is visible
			WebUI.waitForElementVisible(paymentCycle, 20)
			WebUI.delay(2)
		
			// Wait until clickable
			WebUI.waitForElementClickable(paymentCycle, 20)
			WebUI.delay(1)
		
			// Click to open the dropdown
			WebUI.click(paymentCycle)
			WebUI.delay(1)
		
			// Type the option
			//WebUI.sendKeys(paymentCycle, "1st to 10th every month")
			//WebUI.delay(2)
		
			// Navigate to the option
			//WebUI.sendKeys(paymentCycle, Keys.chord(Keys.ARROW_DOWN))
			//WebUI.delay(1)
		
			// Select the option
			WebUI.sendKeys(paymentCycle, Keys.chord(Keys.ENTER))
			//WebUI.sendKeys(paymentCycle, Keys.chord(Keys.ESCAPE))
		}

		@Keyword
		def reference() {
		
			WebUI.click(findTestObject('Object Repository/Mjpplanbuy/reference'))
		
			WebUI.click(findTestObject('Object Repository/Mjpplanbuy/nextbtn'))
			
			WebUI.click(findTestObject('Object Repository/Mjpplanbuy/nextbtn2'))
		}

        @Keyword
        def automate() 
		
		{
			WebUI.click(findTestObject('Object Repository/Mjpplanbuy/automatecheck'))
		}
   
         @Keyword
        def address () {
	
	WebUI.click(findTestObject('Object Repository/Mjpplanbuy/Select_address'))
	WebUI.click(findTestObject('Object Repository/Mjpplanbuy/makepayment'))
         }
	
	@Keyword
	def payment() {

		// Entire Razorpay code goes here

		// Wait for Razorpay iframe
		WebUI.waitForElementVisible(
				findTestObject('Object Repository/ordertestcases/razorpay_iframe'),
				20
				)

		// Switch to iframe
		WebUI.switchToFrame(
				findTestObject('Object Repository/ordertestcases/razorpay_iframe'),
				20
				)

		// Wait for mobile textbox
		WebUI.waitForElementVisible(
				findTestObject('Object Repository/ordertestcases/razorpay_mobile'),
				20
				)

		// Enter mobile number
		WebUI.setText(
				findTestObject('Object Repository/ordertestcases/razorpay_mobile'),
				'7973917069'
				)

		WebUI.click(
				findTestObject('Object Repository/ordertestcases/razorpay_continue')
				)


		//WebUI.waitForElementVisible(
		//	findTestObject('Object Repository/ordertestcases/razorpay_iframe'),
		//20
		//)

		//WebUI.switchToFrame(
		//findTestObject('Object Repository/ordertestcases/razorpay_iframe'),
		//20
		//)


		// click the card option
		WebUI.waitForElementClickable(
				findTestObject('Object Repository/ordertestcases/click_card'),
				20
				)

		WebUI.click(
				findTestObject('Object Repository/ordertestcases/click_card')
				)

		// enter card number

		WebUI.setText(
				findTestObject('Object Repository/ordertestcases/card_num'),
				'4718 6091 0820 4366'
				)

		// enter the Card expiry

		WebUI.waitForElementVisible(
				findTestObject('Object Repository/ordertestcases/card_expiry'),
				20
				)

		WebUI.setText(
				findTestObject('Object Repository/ordertestcases/card_expiry'),
				'12/30'
				)

		// enter the cvv details

		// CVV
		WebUI.setText(
				findTestObject('Object Repository/ordertestcases/card_cvv'),
				'123'
				)

		// card continue button

		WebUI.waitForElementClickable(
				findTestObject('Object Repository/ordertestcases/Card_continue'),
				20
				)

		WebUI.click(
				findTestObject('Object Repository/ordertestcases/Card_continue')
				)

		// razorpayotp fill

		// Wait for OTP field
		WebUI.waitForElementVisible(
				findTestObject('Object Repository/ordertestcases/razorpay_otp'),
				20
				)

		// Enter OTP
		WebUI.setText(
				findTestObject('Object Repository/ordertestcases/razorpay_otp'),
				'123456'
				)



		//continue button for confirm the payment

		WebUI.waitForElementClickable(
				findTestObject('Object Repository/ordertestcases/continue_confirm'),
				20
				)

		WebUI.click(
				findTestObject('Object Repository/ordertestcases/continue_confirm')
				)
   // Back to dashboard
				
				WebUI.click(findTestObject('Object Repository/Mjpplanbuy/backtodash'))
         }}






