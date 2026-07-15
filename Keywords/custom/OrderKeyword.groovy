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

import internal.GlobalVariable

public class OrderKeyword {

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
	def addProduct() {
		//click the submenu(product)
		WebUI.click(findTestObject('Object Repository/ordertestcases/Submenu'))
		WebUI.click(findTestObject('Object Repository/ordertestcases/productmenu'))
		//click the product
		WebUI.click(findTestObject('Object Repository/ordertestcases/selectproduct'))

		//click the size tab
		WebUI.click(findTestObject('Object Repository/ordertestcases/sizetab'))
		// click the size selection
		WebUI.click(findTestObject('Object Repository/ordertestcases/size'))
		//click the add to bag button
		WebUI.click(findTestObject('Object Repository/ordertestcases/addtobag'))
		//customize
		WebUI.click(findTestObject('Object Repository/ordertestcases/customize'))
		//Customize btn click
		WebUI.click(findTestObject('Object Repository/ordertestcases/Custsize_btn'))
	}

	@Keyword
	def checkout() {

		// Checkout process
		WebUI.click(findTestObject('Object Repository/ordertestcases/check_btn'))

		WebUI.waitForElementVisible(
				findTestObject('Object Repository/ordertestcases/check_btn2'),
				20
				)

		WebUI.waitForElementClickable(
				findTestObject('Object Repository/ordertestcases/check_btn2'),
				20
				)

		WebUI.click(
				findTestObject('Object Repository/ordertestcases/check_btn2')
				)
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


		// dashboard button redirect to contniue shopping

		WebUI.waitForElementVisible(
				findTestObject('Object Repository/ordertestcases/cont_shop'),
				30
				)

		WebUI.waitForElementClickable(
				findTestObject('Object Repository/ordertestcases/cont_shop'),
				30
				)

		WebUI.click(
				findTestObject('Object Repository/ordertestcases/cont_shop')

				)
	}
}

