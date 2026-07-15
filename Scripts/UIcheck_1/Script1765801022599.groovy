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
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// Open browser
WebUI.openBrowser('')
WebUI.maximizeWindow()

// Navigate to website
WebUI.navigateToUrl('https://dev.jeweln.me')

// Verify page loads
WebUI.verifyElementVisible(findTestObject('Design/logo'))
WebUI.verifyElementVisible(findTestObject('Design/header'))
WebUI.verifyElementVisible(findTestObject('Design/footer'))

// Verify banner & images
WebUI.verifyElementVisible(findTestObject('Design/banner'))
WebUI.verifyElementVisible(findTestObject('Design/product_Image'))

// Verify buttons are displayed (design only)
WebUI.verifyElementVisible(findTestObject('Design/btn_Primary'))

// Capture UI screenshot
WebUI.takeFullPageScreenshot()

// Responsive design check
WebUI.setViewPortSize(375, 667)   // Mobile
WebUI.takeFullPageScreenshot()

WebUI.setViewPortSize(768, 1024)  // Tablet
WebUI.takeFullPageScreenshot()

WebUI.setViewPortSize(1366, 768)  // Desktop
WebUI.takeFullPageScreenshot()

// Close browser
WebUI.closeBrowser()

