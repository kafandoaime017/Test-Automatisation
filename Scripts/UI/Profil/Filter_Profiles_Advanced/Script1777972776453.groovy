import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import internal.GlobalVariable as GlobalVariable


// =======================
// LOGIN
WebUI.callTestCase(findTestCase('Common/Login'), [:])

WebUI.waitForElementVisible(findTestObject('Auth/page_dashboard'), 10)


// =======================
// FILTRE LOCALISATION
WebUI.click(findTestObject('Profils/btn_filter_location'))

WebUI.waitForElementVisible(findTestObject('Profils/checkbox_root'), 5)

WebUI.click(findTestObject('Profils/checkbox_root'))


// =======================
// FILTRE COMPÉTENCES

// ouvrir dropdown
WebUI.click(findTestObject('Profils/btn_filter_competence'))

// attendre menu
WebUI.waitForElementVisible(findTestObject('Profils/menu_competence'), 10)


// vérifier si TECHNOLOGIES est fermé
boolean isClosed = WebUI.verifyElementPresent(
    findTestObject('Profils/expand_technologies_closed'),
    2,
    FailureHandling.OPTIONAL
)

// ouvrir si nécessaire
if (isClosed) {
    WebUI.click(findTestObject('Profils/expand_technologies'))
}


// attendre JAVA
WebUI.waitForElementVisible(findTestObject('Profils/checkbox_skill_java'), 10)

// scroll + click JAVA
WebUI.scrollToElement(findTestObject('Profils/checkbox_skill_java'), 5)
WebUI.click(findTestObject('Profils/checkbox_skill_java'))


// sélectionner REACT
WebUI.click(findTestObject('Profils/checkbox_skill_react'))

println("✅ Compétences sélectionnées : JAVA + REACT")


// =======================
// FILTRE DATES
WebUI.executeJavaScript(
    "arguments[0].value='2026-05-01'; arguments[0].dispatchEvent(new Event('input', { bubbles: true })); arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
    [WebUI.findWebElement(findTestObject('Profils/input_date_start'), 10)]
)

WebUI.executeJavaScript(
    "arguments[0].value='2026-10-01'; arguments[0].dispatchEvent(new Event('input', { bubbles: true })); arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
    [WebUI.findWebElement(findTestObject('Profils/input_date_end'), 10)]
)


// =======================
WebUI.delay(2)

WebUI.takeScreenshot()

println("🎉 TEST COMPLET RÉUSSI")