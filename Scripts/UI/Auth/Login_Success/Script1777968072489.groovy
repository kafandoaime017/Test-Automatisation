import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable

WebUI.openBrowser('')
WebUI.maximizeWindow()

WebUI.navigateToUrl(GlobalVariable.baseUrl)

WebUI.setText(findTestObject('Auth/input_username'), GlobalVariable.username)
WebUI.setText(findTestObject('Auth/input_password'), GlobalVariable.password)

WebUI.click(findTestObject('Auth/btn_login'))

WebUI.delay(3)
def currentUrl = WebUI.getUrl()
println("URL après login = " + currentUrl)
WebUI.verifyMatch(currentUrl, GlobalVariable.baseUrl + '/dashboard', true)

WebUI.closeBrowser()
