import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')
WebUI.maximizeWindow()

// login
WebUI.callTestCase(findTestCase('Common/Login'), [:])

// ouvrir filtre
WebUI.click(findTestObject('Profils/btn_filter_location'))

// attendre dropdown
WebUI.delay(1)

// cliquer ROOT
WebUI.click(findTestObject('Profils/checkbox_root'))

// vérifier ROOT sélectionné (tag visible)
WebUI.waitForElementVisible(findTestObject('Profils/tag_root_selected'), 10)

// (optionnel) vérifier présence profils
// ex : table ou liste
// WebUI.verifyElementPresent(findTestObject('Profils/list_profiles'), 10)

WebUI.closeBrowser()