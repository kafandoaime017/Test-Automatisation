import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')
WebUI.maximizeWindow()

WebUI.callTestCase(findTestCase('Common/Login'), [:])

WebUI.click(findTestObject('Auth/btn_user_menu'))

WebUI.waitForElementVisible(findTestObject('Auth/button_logout'), 10)
WebUI.click(findTestObject('Auth/button_logout'))

WebUI.waitForElementVisible(findTestObject('Auth/input_username'), 10)

WebUI.closeBrowser()