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

WebUI.openBrowser('https://qa.jwl.scriptofi.io/mjp/auth/login')
WebUI.click(findTestObject('Object Repository/Customer auth/tabemail'))
WebUI.click(findTestObject('Object Repository/Customer auth/emailset'))
WebUI.sendKeys(findTestObject('Object Repository/Customer auth/emailset'),'rabi@yopmail.com')
WebUI.click(findTestObject('Object Repository/ordertestcases/Radiobtn'))
WebUI.sendKeys(findTestObject('Object Repository/ordertestcases/password'),'Test@1234')
WebUI.click(findTestObject('Object Repository/Customer auth/loginsubmit'))

//click the submenu(product)
WebUI.click(findTestObject('Object Repository/ordertestcases/Submenu'))
WebUI.click(findTestObject('Object Repository/ordertestcases/productmenu'))

//Single product add without loop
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

// Delete products from bag

while(true) {


	boolean deleteAvailable = WebUI.verifyElementPresent(
		findTestObject('Object Repository/ordertestcases/deleteproduct'),
		3,
		FailureHandling.OPTIONAL
	)


	if(deleteAvailable) {

		WebUI.click(
			findTestObject('Object Repository/ordertestcases/deleteproduct')
		)


		// confirmation popup

		WebUI.click(
			findTestObject('Object Repository/ordertestcases/deletepopup')
		)


		WebUI.delay(2)


	}
	else {


		WebUI.comment("Bag is empty")
		break

	}

}











// multiple order add in bag 

//String productUrl = "https://qa.jwl.scriptofi.io/collections/bangles/6a3391d0cf73624c62ce5d68"


//for(int i = 1; i <= 1; i++) {

	//WebUI.comment("Adding product count: " + i)


	// open product page again
	//WebUI.navigateToUrl(productUrl)

	//WebUI.waitForPageLoad(10)


	// size tab
	//WebUI.click(
	//	findTestObject('Object Repository/ordertestcases/sizetab')
	//)


	// select size
	//WebUI.click(
	//	findTestObject('Object Repository/ordertestcases/size')
	//)


	// add to bag
	//WebUI.click(
		//findTestObject('Object Repository/ordertestcases/addtobag')
	//)


	// customize
	//WebUI.click(
	//	findTestObject('Object Repository/ordertestcases/customize')
	//)


	//WebUI.click(
	//	findTestObject('Object Repository/ordertestcases/Custsize_btn')
	//)


	//WebUI.delay(2)

//}

// Checkout process
	//WebUI.click(findTestObject('Object Repository/ordertestcases/check_btn'))
	//WebUI.click(findTestObject('Object Repository/ordertestcases/check_btn2'))

//WebUI.click(findTestObject('Object Repository/ordertestcases/deleteproduct'))
//WebUI.click(findTestObject('Object Repository/ordertestcases/deletepopup'))


