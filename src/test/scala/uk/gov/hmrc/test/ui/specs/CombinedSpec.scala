/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.test.ui.specs

import org.scalatest.*
import uk.gov.hmrc.test.ui.adt.AffinityGroup.Organisation
import uk.gov.hmrc.test.ui.adt.CombinedJourneyTaskListSection.*
import uk.gov.hmrc.test.ui.adt.PageSectionStatus.{CannotStartYet, Completed, NotStarted}
import uk.gov.hmrc.test.ui.adt.UploadFile.FourCompaniesFile
import uk.gov.hmrc.test.ui.pages.submission.*
import uk.gov.hmrc.test.ui.pages.submission.SubmissionFeatureTogglePage.{combinedJourneyCheckbox, setToggle}
import uk.gov.hmrc.test.ui.pages.submission.combinedJourneySubmission.*
import uk.gov.hmrc.test.ui.pages.{AccountHomePage, AuthorityWizardPage}
import uk.gov.hmrc.test.ui.specs.tags.*
import uk.gov.hmrc.test.ui.support.InternalAuthorisationSupport.setupInternalAuthorisation
import uk.gov.hmrc.test.ui.support.PageSupport.*
import uk.gov.hmrc.test.ui.support.{PageSupport, TestData}

class CombinedSpec extends BaseSpec {
  override def beforeEach(): Unit = {
    super.beforeEach()
    setToggle(isEnabled = true, combinedJourneyCheckbox)
    AuthorityWizardPage.withAffinityGroup(Organisation).withDsaoEnrolment(TestData.subscriptionId).redirectToHomePage()
    setupInternalAuthorisation
  }

  override def afterEach(): Unit = {
    setToggle(isEnabled = false, combinedJourneyCheckbox)
    super.afterEach()
  }

  Feature("Submit notification and certificate combined journey") {

    Scenario(
      "A notification and certificate task list shows the correct initial state",
      SubmissionUITests,
      ZapTests
    ) {
      Given("an authenticated user lands on the combined journey start page at the start of a new submission")
      navigateToCombinedJourneyStartPage()

      And("the provide sao details status is 'Not Started'")
      CombinedTaskListPage.assertTaskListSectionStatus(ProvideSaoDetails, NotStarted)
      And("the provide sao details status is highlighted blue")
      CombinedTaskListPage.assertStatusHighlightedBlue(ProvideSaoDetails)
      And("the provide sao details link is active")
      CombinedTaskListPage.assertTaskListSectionNameIsHyperlink(ProvideSaoDetails)
      And("the upload submission template status is 'Cannot Start Yet'")
      CombinedTaskListPage.assertTaskListSectionStatus(UploadSubmissionTemplate, CannotStartYet)
      And("the upload submission template status is not highlighted")
      CombinedTaskListPage.assertStatusNotHighlighted(UploadSubmissionTemplate)
      And("the upload submission template link is not active")
      CombinedTaskListPage.assertTaskListSectionNameIsNotHyperlink(UploadSubmissionTemplate)
      And("the submit notification status is 'Cannot Start Yet'")
      CombinedTaskListPage.assertTaskListSectionStatus(SubmitNotification, CannotStartYet)
      And("the submit notification status is not highlighted")
      CombinedTaskListPage.assertStatusNotHighlighted(SubmitNotification)
      And("the submit notification link is not active")
      CombinedTaskListPage.assertTaskListSectionNameIsNotHyperlink(SubmitNotification)
      And("the submit certificate status is 'Cannot Start Yet'")
      CombinedTaskListPage.assertTaskListSectionStatus(SubmitCertificate, CannotStartYet)
      And("the submit certificate status is not highlighted")
      CombinedTaskListPage.assertStatusNotHighlighted(SubmitCertificate)
      And("the submit certificate link is not active")
      CombinedTaskListPage.assertTaskListSectionNameIsNotHyperlink(SubmitCertificate)
    }

    Scenario(
      "Complete a notification and certificate providing details for a single SAO in the financial year",
      NotificationUITests,
      SubmissionUITests,
      ZapTests,
      SoloTests
    ) {
      Given("an authenticated user lands on the 'More than one SAO' page")
      goToMoreThanOneSaoPageFromHomePage()
      goToSingleSaoJourney()

      When("the 'Continue' button is clicked after an SAO name is entered")
      SingleSaoNamePage.addName("Jane Doe")
      And("the user clicks the continue button")
      SingleSaoNamePage.clickSubmissionButton()

      Then("the user lands on the 'Submit a notification and certificate' start page")
      assertOnPage(CombinedTaskListPage)

      And("the 'Provide SAO Details' status is Completed")
      CombinedTaskListPage.assertTaskListSectionStatus(ProvideSaoDetails, Completed)
      And("the 'Provide SAO Details' status is not highlighted")
      CombinedTaskListPage.assertStatusNotHighlighted(ProvideSaoDetails)
      And("the 'Provide SAO Details' link is a hyperlink")
      CombinedTaskListPage.assertTaskListSectionNameIsHyperlink(ProvideSaoDetails)
      And("the 'Upload Submission Template' status is Not Started")
      CombinedTaskListPage.assertTaskListSectionStatus(UploadSubmissionTemplate, NotStarted)
      And("the 'Upload Submission Template' status is highlighted blue")
      CombinedTaskListPage.assertStatusHighlightedBlue(UploadSubmissionTemplate)
      And("the 'Upload Submission Template' link is a hyperlink")
      CombinedTaskListPage.assertTaskListSectionNameIsHyperlink(UploadSubmissionTemplate)
      And("the 'Submit Notification' status is Cannot Start Yet")
      CombinedTaskListPage.assertTaskListSectionStatus(SubmitNotification, CannotStartYet)
      And("the 'Submit Notification' status is not highlighted")
      CombinedTaskListPage.assertStatusNotHighlighted(SubmitNotification)
      And("the 'Submit Notification' section name is not a hyperlink")
      CombinedTaskListPage.assertTaskListSectionNameIsNotHyperlink(SubmitNotification)
      And("the submit certificate status is 'Cannot Start Yet'")
      CombinedTaskListPage.assertTaskListSectionStatus(SubmitCertificate, CannotStartYet)
      And("the submit certificate status is not highlighted")
      CombinedTaskListPage.assertStatusNotHighlighted(SubmitCertificate)
      And("the submit certificate link is not active")
      CombinedTaskListPage.assertTaskListSectionNameIsNotHyperlink(SubmitCertificate)

      When("the 'Upload the submission template' link is clicked")
      CombinedTaskListPage.clickTaskListSectionLink(UploadSubmissionTemplate)

      Then("the user lands on the 'Upload a submission template' page")
      assertOnPage(UploadSubmissionTemplatePage)

      When("the 'Continue' button is clicked after choosing a valid file for upload")
      UploadSubmissionTemplatePage.upload(FourCompaniesFile)

      Then("the user lands on the 'Review the companies in your notification' page")
      assertOnPage(UploadTablePage)

      When("the 'Continue' button is clicked")
      UploadTablePage.clickSubmissionButton()

      Then("the user lands on the 'Submit a notification' start page")
      assertOnPage(CombinedTaskListPage)

      And("the 'Provide SAO Details' status is Completed")
      CombinedTaskListPage.assertTaskListSectionStatus(ProvideSaoDetails, Completed)
      And("the 'Provide SAO Details' status is not highlighted")
      CombinedTaskListPage.assertStatusNotHighlighted(ProvideSaoDetails)
      And("the 'Provide SAO Details' link is a hyperlink")
      CombinedTaskListPage.assertTaskListSectionNameIsHyperlink(ProvideSaoDetails)
      And("the 'Upload Submission Template' status is Completed")
      CombinedTaskListPage.assertTaskListSectionStatus(UploadSubmissionTemplate, Completed)
      And("the 'Upload Submission Template' status is not highlighted")
      CombinedTaskListPage.assertStatusNotHighlighted(UploadSubmissionTemplate)
      And("the 'Upload Submission Template' link is a hyperlink")
      CombinedTaskListPage.assertTaskListSectionNameIsHyperlink(UploadSubmissionTemplate)
      And("the 'Submit Notification' status is Not Started")
      CombinedTaskListPage.assertTaskListSectionStatus(SubmitNotification, NotStarted)
      And("the 'Submit Notification' status is highlighted blue")
      CombinedTaskListPage.assertStatusHighlightedBlue(SubmitNotification)
      And("the 'Submit Notification' section name is a hyperlink")
      CombinedTaskListPage.assertTaskListSectionNameIsHyperlink(SubmitNotification)
      And("the submit certificate status is 'Cannot Start Yet'")
      CombinedTaskListPage.assertTaskListSectionStatus(SubmitCertificate, CannotStartYet)
      And("the submit certificate status is not highlighted")
      CombinedTaskListPage.assertStatusNotHighlighted(SubmitCertificate)
      And("the submit certificate link is not active")
      CombinedTaskListPage.assertTaskListSectionNameIsNotHyperlink(SubmitCertificate)

      When("the 'submit a notification' task is completed with default selections")
      And("the user lands on the 'Submit a notification' complete page")
      completeSubmitANotificationFromTaskListWithDefaultSelections()

      Then("the user is on the loading spinner page")
      NotificationSpinnerPage.assertOnPage()

      And("the user lands on the 'Confirmation' page")
      assertOnPage(NotificationConfirmationPage)

      And("a unique reference number is displayed on screen")
      NotificationConfirmationPage.assertReferenceNumberEquals(NotificationConfirmationPage.notificationReference)

      And("the expected 'download a pdf' link is present")
      NotificationConfirmationPage.assertLinkHasTextOnPage(
        NotificationConfirmationPage.downloadPdfLink,
        "download a PDF"
      )

      And("the expected 'print this page' link is present")
      NotificationConfirmationPage.assertLinkHasTextOnPage(
        NotificationConfirmationPage.printPageLink,
        "print this page"
      )

      And("the 'download a pdf' link targets the notification pdf download route")
      NotificationConfirmationPage.assertDownloadPdfLinkTargetsPdf()

      When("the user clicks continue")
      NotificationConfirmationPage.clickSubmissionButton()

      Then("the user lands on Task list page")
      assertOnPage(CombinedTaskListPage)

      And("the 'Provide SAO Details' status is Completed")
      CombinedTaskListPage.assertTaskListSectionStatus(ProvideSaoDetails, Completed)
      And("the 'Provide SAO Details' status is not highlighted")
      CombinedTaskListPage.assertStatusNotHighlighted(ProvideSaoDetails)
      And("the 'Provide SAO Details' link is not a hyperlink")
      CombinedTaskListPage.assertTaskListSectionNameIsHyperlink(ProvideSaoDetails)
      And("the 'Upload Submission Template' status is Completed")
      CombinedTaskListPage.assertTaskListSectionStatus(UploadSubmissionTemplate, Completed)
      And("the 'Upload Submission Template' status is not highlighted")
      CombinedTaskListPage.assertStatusNotHighlighted(UploadSubmissionTemplate)
      And("the 'Upload Submission Template' link is not a hyperlink")
      CombinedTaskListPage.assertTaskListSectionNameIsHyperlink(UploadSubmissionTemplate)
      And("the 'Submit Notification' status is Completed")
      CombinedTaskListPage.assertTaskListSectionStatus(SubmitNotification, Completed)
      And("the 'Submit Notification' status is not highlighted")
      CombinedTaskListPage.assertStatusNotHighlighted(SubmitNotification)
      And("the 'Submit Notification' section name is not a hyperlink")
      CombinedTaskListPage.assertTaskListSectionNameIsHyperlink(SubmitNotification)
      And("the 'Submit certificate' status is Not Started")
      CombinedTaskListPage.assertTaskListSectionStatus(SubmitCertificate, NotStarted)
      And("the 'Submit certificate' status is highlighted blue")
      CombinedTaskListPage.assertStatusHighlightedBlue(SubmitCertificate)
      And("the 'Submit certificate' section name is a hyperlink")
      CombinedTaskListPage.assertTaskListSectionNameIsHyperlink(SubmitCertificate)

//      ToDo List :
//        Submit the certificate
    }
  }

  private def completeSubmitANotificationFromTaskListWithDefaultSelections(): Unit = {
    When("the user clicks the 'Submit Notification' link")
    CombinedTaskListPage.clickTaskListSectionLink(SubmitNotification)

    Then("the user is on the 'Additional Information' page")
    assertOnPage(AdditionalInformationPage)

    When("the user clicks the skip button")
    AdditionalInformationPage.clickSkipButton()

    Then("the user is on the 'Confirm Notification' page")
    assertOnPage(ConfirmNotificationPage)
    When("the user clicks the continue button")
    ConfirmNotificationPage.clickSubmissionButton()

    Then("the user is on the 'Check Your Answers' page")
    assertOnPage(CheckYourAnswersPage)
    When("the user clicks the continue button")
    CheckYourAnswersPage.clickSubmissionButton()
  }

  private def goToMoreThanOneSaoPageFromHomePage(): Unit = {
    assertOnPage(AccountHomePage)
    navigateToCombinedJourneyStartPage()
    CombinedTaskListPage.clickTaskListSectionLink(ProvideSaoDetails)
    assertOnPage(MoreThanOneSaoPage)
  }

  private def goToSingleSaoJourney(): Unit = {
    MoreThanOneSaoPage.clickNoRadioButton()
    MoreThanOneSaoPage.clickSubmissionButton()
    assertOnPage(SingleSaoNamePage)
  }

  private def navigateToCombinedJourneyStartPage(): Unit = {
    assertOnPage(AccountHomePage)
    AccountHomePage.clickMakeSubmissionLink()
    assertOnPage(SubmissionTypePage)
    SubmissionTypePage.clickCombinedRadioButton()
    SubmissionTypePage.clickSubmissionButton()
    assertOnPage(CombinedTaskListPage)
  }
}
