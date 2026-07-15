import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webui.driver.DriverFactory
import org.openqa.selenium.By
import org.openqa.selenium.WebElement
import org.openqa.selenium.WebDriver
import org.openqa.selenium.JavascriptExecutor
import java.io.FileWriter

// ✅ Open browser and website
WebUI.openBrowser('')
WebUI.navigateToUrl('https://admin.qa.jwl.scriptofi.io/')
WebUI.maximizeWindow()

// Wait for Email field
WebUI.waitForElementVisible(findTestObject('Object Repository/email'), 10)
WebUI.setText(findTestObject('Object Repository/email'), 'daisy@yopmail.com') 

// Wait for Password field
WebUI.waitForElementVisible(findTestObject('Object Repository/adminpass'), 10)
WebUI.setText(findTestObject('Object Repository/adminpass'), 'Test@1234')

// Click Login button
WebUI.click(findTestObject('Object Repository/login_button'))


// Wait for dashboard
WebUI.waitForPageLoad(10)
WebUI.verifyElementPresent(findTestObject('Dashboard/home_identifier'), 10)
WebUI.maximizeWindow()

// ✅ Get the WebDriver instance
WebDriver driver = DriverFactory.getWebDriver()

// ✅ Scroll to load full page
JavascriptExecutor js = (JavascriptExecutor) driver
Long lastHeight = (Long) js.executeScript("return document.body.scrollHeight")

while (true) {
	js.executeScript("window.scrollTo(0, document.body.scrollHeight);")
	WebUI.delay(2)
	Long newHeight = (Long) js.executeScript("return document.body.scrollHeight")
	if (newHeight.equals(lastHeight)) break
	lastHeight = newHeight
}

// ✅ Find all text elements
List<WebElement> elements = driver.findElements(By.xpath("//*[normalize-space(string()) != '']"))

// ✅ Create CSV writer once, before the loop
FileWriter writer = new FileWriter("C:\\Users\\Diksha Rana\\Downloads\\Preetwebsite_Sheet1.csv")
writer.append("Text,Font Family,Font Weight, Font Size,Result\n")

// ✅ Loop through elements and log fonts
for (WebElement el : elements) {
	if (!el.isDisplayed()) continue
	String text = el.getText().trim()
	if (text.length() == 0) continue

	String fontFamily = el.getCssValue("font-family")
	String fontWeight = el.getCssValue("font-weight")
	String fontsize =el.getCssValue("font-size")
	boolean fontOk = fontFamily.toLowerCase().contains("Poppins")
	boolean weightOk = ["400"].contains(fontWeight)
	boolean fontsizeOk= ["12"].contains(fontsize)
	String result = (fontOk && weightOk && fontsizeOk) ? "Pass" : "Fail"

	writer.append("\"${text}\",\"${fontFamily}\",\"${fontWeight}\",\"${fontsize}\",\"${result}\"\n")
}

// ✅ Finish writing the file
writer.flush()
writer.close()

WebUI.closeBrowser()
