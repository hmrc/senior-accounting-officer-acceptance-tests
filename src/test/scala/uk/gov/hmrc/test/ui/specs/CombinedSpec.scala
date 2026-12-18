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
import uk.gov.hmrc.test.ui.adt.UploadFile.*
import uk.gov.hmrc.test.ui.pages.submission.*
import uk.gov.hmrc.test.ui.pages.submission.SubmissionFeatureTogglePage.{combinedJourneyCheckbox, setToggle}
import uk.gov.hmrc.test.ui.pages.submission.combinedJourneySubmission.*
import uk.gov.hmrc.test.ui.pages.{AccountHomePage, AuthorityWizardPage}
import uk.gov.hmrc.test.ui.specs.tags.*
import uk.gov.hmrc.test.ui.support.InternalAuthorisationSupport.setupInternalAuthorisation
import uk.gov.hmrc.test.ui.support.PageSupport.*
import uk.gov.hmrc.test.ui.support.{PageSupport, TestData}

import java.time.LocalDate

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
      CombinedUITests,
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
      SubmissionUITests,
      CombinedUITests,
      ZapTests
    ) {
      Given("an authenticated user lands on the 'More than one SAO' page")
      goToMoreThanOneSaoPageFromHomePage()
      goToSingleSaoJourney()

      When("the 'Continue' button is clicked after an SAO name is entered")
      SingleSaoNamePage.addName("Jane Doe")

      And("the user clicks the continue button")
      SingleSaoNamePage.clickSubmissionButton()

      Then("the user lands on the 'Submit a notification and certificate' task list page")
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
      UploadSubmissionTemplatePage.upload(ValidNotificationAndCertificateDataFile)

      Then("the user lands on the 'Review the companies in your notification' page")
      assertOnPage(ReviewCompaniesPage)

      When("the user clicks the continue button")
      ReviewCompaniesPage.clickSubmissionButton()

      Then("the user lands on the 'Submit a notification and certificate' start page")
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

      When("the user completes the 'submit a notification' journey from the task list with default selections")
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

      When("the user clicks the continue button")
      NotificationConfirmationPage.clickSubmissionButton()

      Then("the user lands on 'Submit a notification and certificate' list page")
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

      When("the 'Submit the certificate' link is clicked")
      CombinedTaskListPage.clickTaskListSectionLink(SubmitCertificate)

      Then("the user lands on the 'What is the name of the SAO responsible for the certificate?' page")
      assertOnPage(CertificateSaoFullNamePage)

      When("the user clicks 'Continue' button after adding a valid SAO name")
      CertificateSaoFullNamePage.addName(TestData.firstPersonName)
      CertificateSaoFullNamePage.clickSubmissionButton()

      Then("the user lands on the 'What is the email address for SAO name?' page")
      assertOnPage(CertificateSaoEmailPage)

      When("the user enters the SAO’s email")
      CertificateSaoEmailPage.addEmail(TestData.firstPersonEmail)

      And("the user clicks the continue button")
      CertificateSaoEmailPage.clickSubmissionButton()

      Then("the user lands on the 'Review the companies with a qualified certificate' page")
      assertOnPage(UploadReviewQualifiedPage)

      When("the user clicks the continue button")
      UploadReviewQualifiedPage.clickSubmissionButton()

      Then("the user lands on the 'Review the companies with an unqualified certificate' page")
      assertOnPage(UploadReviewUnqualifiedPage)

      When("the user clicks the continue button")
      UploadReviewUnqualifiedPage.clickSubmissionButton()

      Then("the user lands on the 'Additional information about your certificate' page")
      assertOnPage(CertificateAdditionalInformationPage)

      When("the user enters additional information")
      CertificateAdditionalInformationPage.addInformation("additional information for this certificate")

      And("the user clicks the continue button")
      CertificateAdditionalInformationPage.clickSubmissionButton()

      Then("the user lands on the 'Who is submitting' page")
      assertOnPage(CertificateWhoIsSubmittingPage)

      When("the user selects 'The SAO' radio option")
      CertificateWhoIsSubmittingPage.clickSaoSubmitterRadioButton()

      And("the user clicks the continue button")
      CertificateWhoIsSubmittingPage.clickSubmissionButton()

      Then("the user lands on the SAO’s 'Declaration' page")
      assertOnPage(CertificateDeclarationSaoPage)

      When("the user enters the responsible SAO full name")
      CertificateDeclarationSaoPage.addSaoName(TestData.firstPersonName)

      And("the user clicks the continue button")
      CertificateDeclarationSaoPage.clickSubmissionButton()

      Then("the user lands on the 'Check your answers' page")
      assertOnPage(CertificateCheckYourAnswersPage)
      assertTextOnPage(CertificateCheckYourAnswersPage.certificateSaoFullNameValue, TestData.firstPersonName)
      assertTextOnPage(CertificateCheckYourAnswersPage.certificateSaoEmailValue, TestData.firstPersonEmail)
      assertTextOnPage(CertificateCheckYourAnswersPage.certificateWhoIsSubmittingValue, "The SAO")
      assertTextOnPage(CertificateCheckYourAnswersPage.certificateDeclarationSaoValue, TestData.firstPersonName)
      assertTextOnPage(
        CertificateCheckYourAnswersPage.certificateAdditionalInformationValue,
        "additional information for this certificate"
      )

      When("the user clicks the continue button")
      CertificateCheckYourAnswersPage.clickSubmissionButton()

      Then("the user is on the loading spinner page")
      CertificateSpinnerPage.assertOnPage()

      And("the user is on the 'Certificate confirmation' page")
      CertificateConfirmationPage.assertUrl()

      And("the expected page title is displayed")
      assertPageTitle(CertificateConfirmationPage.pageTitle)

      And("the expected reference is displayed on the url")
      CertificateConfirmationPage.assertReferenceNumberMatchesUrl()

      And("the expected 'download a pdf' link is present")
      CertificateConfirmationPage.assertLinkHasTextOnPage(
        CertificateConfirmationPage.downloadPdfLink,
        "download a PDF (English)"
      )

      And("the expected 'print this page' link is present")
      CertificateConfirmationPage.assertLinkHasTextOnPage(CertificateConfirmationPage.printPageLink, "print this page")

      And("the 'download a pdf' link targets the certificate pdf download route")
      CertificateConfirmationPage.assertDownloadPdfLinkTargetsPdf()

      When("the user clicks the continue button")
      CertificateConfirmationPage.clickSubmissionButton()

      Then("the user lands on 'Submit a notification and certificate' list page")
      assertUrl(CombinedTaskListPage.taskListCompletedPageUrl)

      And("the 'Provide SAO Details' status is Completed")
      CombinedTaskListPage.assertTaskListSectionStatus(ProvideSaoDetails, Completed)
      And("the 'Provide SAO Details' status is not highlighted")
      CombinedTaskListPage.assertStatusNotHighlighted(ProvideSaoDetails)
      And("the 'Provide SAO Details' link is a hyperlink")
      CombinedTaskListPage.assertTaskListSectionNameIsNotHyperlink(ProvideSaoDetails)
      And("the 'Upload Submission Template' status is Completed")
      CombinedTaskListPage.assertTaskListSectionStatus(UploadSubmissionTemplate, Completed)
      And("the 'Upload Submission Template' status is not highlighted")
      CombinedTaskListPage.assertStatusNotHighlighted(UploadSubmissionTemplate)
      And("the 'Upload Submission Template' link is a hyperlink")
      CombinedTaskListPage.assertTaskListSectionNameIsNotHyperlink(UploadSubmissionTemplate)
      And("the 'Submit Notification' status is Not Started")
      CombinedTaskListPage.assertTaskListSectionStatus(SubmitNotification, Completed)
      And("the 'Submit Notification' status is highlighted blue")
      CombinedTaskListPage.assertStatusNotHighlighted(SubmitNotification)
      And("the 'Submit Notification' section name is a hyperlink")
      CombinedTaskListPage.assertTaskListSectionNameIsNotHyperlink(SubmitNotification)
      And("the submit certificate status is 'Cannot Start Yet'")
      CombinedTaskListPage.assertTaskListSectionStatus(SubmitCertificate, Completed)
      And("the submit certificate status is not highlighted")
      CombinedTaskListPage.assertStatusNotHighlighted(SubmitCertificate)
      And("the submit certificate link is not active")
      CombinedTaskListPage.assertTaskListSectionNameIsNotHyperlink(SubmitCertificate)
    }

    Scenario(
      "Complete multi-SAO notification and certification with authorised submitter details",
      SubmissionUITests,
      CombinedUITests,
      ZapTests
    ) {
      Given("an authenticated user lands on the 'More than one SAO' page")
      goToMoreThanOneSaoPageFromHomePage()
      goToMultiSaoJourney()

      When("the user adds a Last SAO name")
      LastSaoNamePage.addName("Jerry Hatrix")
      And("the user clicks the continue button")
      LastSaoNamePage.clickSubmissionButton()

      Then("the user lands on the 'What date did Jerry Hatrix become the SAO' page")
      assertOnPage(LastSaoStartDatePage)

      When("the user adds a date 30 days in the past")
      LastSaoStartDatePage.addDate(LocalDate.now().minusDays(30))
      And("the user clicks the continue button")
      LastSaoStartDatePage.clickSubmissionButton()

      Then("the user lands on the 'Who was the SAO before Jerry Hatrix' question page")
      assertOnPage(PreviousSaoNamePage)

      When("the user adds a name for a preceding SAO")
      PreviousSaoNamePage.addName("Jock B")
      And("the user clicks the continue button")
      PreviousSaoNamePage.clickSubmissionButton()

      Then("the user lands on the 'When did Jock B’s responsibility as the SAO start' page")
      assertOnPage(PreviousSaoStartDatePage)

      When("the user adds a date 45 days in the past")
      PreviousSaoStartDatePage.addDate(LocalDate.now().minusDays(45))
      And("the user clicks the continue button")
      PreviousSaoStartDatePage.clickSubmissionButton()

      Then("the user lands on the 'When did Jock B stop being the SAO' page")
      assertOnPage(PreviousSaoEndDatePage)
      And("the heading is 'When did Jock B stop being the SAO?'")
      PreviousSaoEndDatePage.assertHeadingMatches("When did Jock B stop being the SAO?")

      When("the user adds a date 35 days in the past")
      LastSaoStartDatePage.addDate(LocalDate.now().minusDays(35))
      And("the user clicks the continue button")
      PreviousSaoEndDatePage.clickSubmissionButton()

      Then(
        "the user lands on the 'Have you added all the SAO for the financial year this notification relates to' page"
      )
      assertOnPage(MultiSaoAreAllAddedPage)

      When("the user clicks the Yes radio button")
      MultiSaoAreAllAddedPage.clickYesRadioButton()
      And("the user clicks the continue button")
      MultiSaoAreAllAddedPage.clickSubmissionButton()

      Then("the user lands on the 'Submit a notification and certificate' task list page")
      assertOnPage(CombinedTaskListPage)

      When("the 'Upload the submission template' link is clicked")
      CombinedTaskListPage.clickTaskListSectionLink(UploadSubmissionTemplate)

      Then("the user lands on the 'Upload a submission template' page")
      assertOnPage(UploadSubmissionTemplatePage)

      When("the 'Continue' button is clicked after choosing a valid file for upload")
      UploadSubmissionTemplatePage.upload(ValidNotificationAndCertificateDataFile)

      Then("the user lands on the 'Review the companies in your notification' page")
      assertOnPage(ReviewCompaniesPage)

      When("the user clicks the continue button")
      ReviewCompaniesPage.clickSubmissionButton()

      Then("the user lands on the 'Submit a notification and certificate' start page")
      assertOnPage(CombinedTaskListPage)

      When("the user completes the 'submit a notification' journey from the task list with default selections")
      completeSubmitANotificationFromTaskListWithDefaultSelections()

      Then("the user is on the loading spinner page")
      NotificationSpinnerPage.assertOnPage()

      And("the user lands on the 'Confirmation' page")
      assertOnPage(NotificationConfirmationPage)

      When("the user clicks the continue button")
      NotificationConfirmationPage.clickSubmissionButton()

      Then("the user lands on 'Submit a notification and certificate' list page")
      assertOnPage(CombinedTaskListPage)

      When("the 'Submit the certificate' link is clicked")
      CombinedTaskListPage.clickTaskListSectionLink(SubmitCertificate)

      Then("the user lands on the 'What is the name of the SAO responsible for the certificate?' page")
      assertOnPage(CertificateSaoFullNamePage)

      When("the user clicks 'Continue' button after adding a valid SAO name")
      CertificateSaoFullNamePage.addName(TestData.firstPersonName)
      CertificateSaoFullNamePage.clickSubmissionButton()

      Then("the user lands on the 'What is the email address for SAO name?' page")
      assertOnPage(CertificateSaoEmailPage)

      When("the user enters the SAO’s email")
      CertificateSaoEmailPage.addEmail(TestData.firstPersonEmail)

      And("the user clicks the continue button")
      CertificateSaoEmailPage.clickSubmissionButton()

      Then("the user lands on the 'Review the companies with a qualified certificate' page")
      assertOnPage(UploadReviewQualifiedPage)

      When("the user clicks the continue button")
      UploadReviewQualifiedPage.clickSubmissionButton()

      Then("the user lands on the 'Review the companies with an unqualified certificate' page")
      assertOnPage(UploadReviewUnqualifiedPage)

      When("the user clicks the continue button")
      UploadReviewUnqualifiedPage.clickSubmissionButton()

      Then("the user lands on the 'Additional information about your certificate' page")
      assertOnPage(CertificateAdditionalInformationPage)

      When("the user enters additional information")
      CertificateAdditionalInformationPage.addInformation("additional information for this certificate")

      And("the user clicks the continue button")
      CertificateAdditionalInformationPage.clickSubmissionButton()

      Then("the user lands on the 'Who is submitting' page")
      assertOnPage(CertificateWhoIsSubmittingPage)

      When("the user selects 'A person authorised to submit on behalf of the SAO' radio option")
      CertificateWhoIsSubmittingPage.clickStandInSubmitterRadioButton()

      And("the user clicks 'Continue'")
      CertificateWhoIsSubmittingPage.clickSubmissionButton()

      Then("the user lands on the 'SAO stand-in declaration' page")
      assertOnPage(CertificateDeclarationStandInPage)

      When("the user enters a SAO name")
      CertificateDeclarationStandInPage.addSaoName(TestData.firstPersonName)

      And("the user enters stand-in submitter name")
      CertificateDeclarationStandInPage.addStandInSubmitterName(TestData.secondPersonName)

      When("the 'Confirm' button is clicked")
      CertificateDeclarationStandInPage.clickSubmissionButton()

      Then("the user lands on the 'Check your answers' page")
      assertOnPage(CertificateCheckYourAnswersPage)

      And("the user is shown the relevant authorised SAO entries")
      assertTextOnPage(CertificateCheckYourAnswersPage.certificateDeclarationSaoValue, TestData.firstPersonName)
      assertTextOnPage(CertificateCheckYourAnswersPage.certificateDeclarationStandInValue, TestData.secondPersonName)

      When("the user clicks the continue button")
      CertificateCheckYourAnswersPage.clickSubmissionButton()

      Then("the user is on the loading spinner page")
      CertificateSpinnerPage.assertOnPage()

      And("the user is on the 'Certificate confirmation' page")
      CertificateConfirmationPage.assertUrl()

      When("the user clicks the continue button")
      CertificateConfirmationPage.clickSubmissionButton()

      Then("the user lands on 'Submit a notification and certificate' list page")
      assertUrl(CombinedTaskListPage.taskListCompletedPageUrl)
    }

    Scenario(
      "Display Qualified page when the uploaded certificate file contains qualified records",
      SubmissionUITests,
      CombinedUITests,
      ZapTests
    ) {
      Given("an authenticated user lands on the 'More than one SAO' page")
      goToMoreThanOneSaoPageFromHomePage()
      goToSingleSaoJourney()

      When("the 'Continue' button is clicked after an SAO name is entered")
      SingleSaoNamePage.addName("Jane Doe")
      SingleSaoNamePage.clickSubmissionButton()

      And("the 'Upload the submission template' link is clicked")
      CombinedTaskListPage.clickTaskListSectionLink(UploadSubmissionTemplate)

      And("the 'Continue' button is clicked after choosing a Qualified file for upload")
      UploadSubmissionTemplatePage.upload(QualifiedFourCompaniesFile)

      And("the user clicks the continue button on the review companies page")
      ReviewCompaniesPage.clickSubmissionButton()

      And("the user completes the 'submit the notification' journey from the task list with default selections")
      completeSubmitANotificationFromTaskListWithDefaultSelections()

      Then("the user is on the loading spinner page")
      NotificationSpinnerPage.assertOnPage()

      When("the user clicks the continue button on the confirmation page")
      NotificationConfirmationPage.clickSubmissionButton()

      And("the 'Submit the certificate' link is clicked")
      CombinedTaskListPage.clickTaskListSectionLink(SubmitCertificate)

      And("the user clicks 'Continue' button after adding a valid SAO name")
      CertificateSaoFullNamePage.addName(TestData.firstPersonName)
      CertificateSaoFullNamePage.clickSubmissionButton()

      And("the user clicks 'Continue' button after adding the SAO’s email")
      CertificateSaoEmailPage.addEmail(TestData.firstPersonEmail)
      CertificateSaoEmailPage.clickSubmissionButton()

      Then("the user lands on the 'Review the companies with an qualified certificate' page")
      assertOnPage(UploadReviewQualifiedPage)

      When("the user clicks the continue button")
      UploadReviewQualifiedPage.clickSubmissionButton()

      And("the user clicks 'Continue' button after adding the additional information")
      CertificateAdditionalInformationPage.addInformation("additional information for this certificate")
      CertificateAdditionalInformationPage.clickSubmissionButton()

      And("the user selects 'A person authorised to submit on behalf of the SAO' radio option")
      CertificateWhoIsSubmittingPage.clickStandInSubmitterRadioButton()

      And("the user clicks the continue button")
      CertificateWhoIsSubmittingPage.clickSubmissionButton()

      And("the user enters a SAO name and stand-in submitter name")
      CertificateDeclarationStandInPage.addSaoName(TestData.firstPersonName)
      CertificateDeclarationStandInPage.addStandInSubmitterName(TestData.secondPersonName)

      And("the 'Confirm' button is clicked")
      CertificateDeclarationStandInPage.clickSubmissionButton()

      And("the user clicks the Check Your Answers page 'continue' button")
      CertificateCheckYourAnswersPage.clickSubmissionButton()

      Then("the user is on the loading spinner page")
      CertificateSpinnerPage.assertOnPage()

      And("the user is on the 'Certificate confirmation' page")
      CertificateConfirmationPage.assertUrl()

      When("the user clicks the continue button")
      CertificateConfirmationPage.clickSubmissionButton()

      Then("the user lands on 'Submit a notification and certificate' list page")
      assertUrl(CombinedTaskListPage.taskListCompletedPageUrl)
    }

    Scenario(
      "Display Unqualified page when the uploaded certificate file contains unqualified records",
      SubmissionUITests,
      CombinedUITests,
      ZapTests
    ) {
      Given("an authenticated user lands on the 'More than one SAO' page")
      goToMoreThanOneSaoPageFromHomePage()
      goToSingleSaoJourney()

      When("the 'Continue' button is clicked after an SAO name is entered")
      SingleSaoNamePage.addName("Jane Doe")
      SingleSaoNamePage.clickSubmissionButton()

      And("the 'Upload the submission template' link is clicked")
      CombinedTaskListPage.clickTaskListSectionLink(UploadSubmissionTemplate)

      And("the 'Continue' button is clicked after choosing a Unqualified file for upload")
      UploadSubmissionTemplatePage.upload(UnqualifiedFourCompaniesFile)

      And("the user clicks the continue button on the review companies page")
      ReviewCompaniesPage.clickSubmissionButton()

      And("the user completes the 'submit the notification' journey from the task list with default selections")
      completeSubmitANotificationFromTaskListWithDefaultSelections()

      Then("the user is on the loading spinner page")
      NotificationSpinnerPage.assertOnPage()

      When("the user clicks the continue button on the confirmation page")
      NotificationConfirmationPage.clickSubmissionButton()

      And("the 'Submit the certificate' link is clicked")
      CombinedTaskListPage.clickTaskListSectionLink(SubmitCertificate)

      And("the user clicks 'Continue' button after adding a valid SAO name")
      CertificateSaoFullNamePage.addName(TestData.firstPersonName)
      CertificateSaoFullNamePage.clickSubmissionButton()

      And("the user clicks 'Continue' button after adding the SAO’s email")
      CertificateSaoEmailPage.addEmail(TestData.firstPersonEmail)
      CertificateSaoEmailPage.clickSubmissionButton()

      Then("the user lands on the 'Review the companies with an unqualified certificate' page")
      assertOnPage(UploadReviewUnqualifiedPage)

      When("the user clicks the continue button")
      UploadReviewUnqualifiedPage.clickSubmissionButton()

      And("the user clicks 'Continue' button after adding the additional information")
      CertificateAdditionalInformationPage.addInformation("additional information for this certificate")
      CertificateAdditionalInformationPage.clickSubmissionButton()

      And("the user selects 'A person authorised to submit on behalf of the SAO' radio option")
      CertificateWhoIsSubmittingPage.clickStandInSubmitterRadioButton()

      And("the user clicks the continue button")
      CertificateWhoIsSubmittingPage.clickSubmissionButton()

      And("the user enters a SAO name and stand-in submitter name")
      CertificateDeclarationStandInPage.addSaoName(TestData.firstPersonName)
      CertificateDeclarationStandInPage.addStandInSubmitterName(TestData.secondPersonName)

      And("the 'Confirm' button is clicked")
      CertificateDeclarationStandInPage.clickSubmissionButton()

      And("the user clicks the Check Your Answers page 'continue' button")
      CertificateCheckYourAnswersPage.clickSubmissionButton()

      Then("the user is on the loading spinner page")
      CertificateSpinnerPage.assertOnPage()

      And("the user is on the 'Certificate confirmation' page")
      CertificateConfirmationPage.assertUrl()

      When("the user clicks the continue button")
      CertificateConfirmationPage.clickSubmissionButton()

      Then("the user lands on 'Submit a notification and certificate' list page")
      assertUrl(CombinedTaskListPage.taskListCompletedPageUrl)
    }
  }

  private def goToMultiSaoJourney(): Unit = {
    MoreThanOneSaoPage.clickYesRadioButton()
    MoreThanOneSaoPage.clickSubmissionButton()
    assertOnPage(LastSaoNamePage)
  }

  private def completeSubmitANotificationFromTaskListWithDefaultSelections(): Unit = {
    When("the user clicks the 'Submit Notification' link")
    CombinedTaskListPage.clickTaskListSectionLink(SubmitNotification)

    Then("the user is on the 'Additional Information' page")
    assertOnPage(NotificationAdditionalInformationPage)

    When("the user clicks the skip button")
    NotificationAdditionalInformationPage.clickSkipButton()

    Then("the user is on the 'Confirm Notification' page")
    assertOnPage(ConfirmNotificationPage)
    When("the user clicks the continue button")
    ConfirmNotificationPage.clickSubmissionButton()

    Then("the user is on the 'Check Your Answers' page")
    assertOnPage(NotificationCheckYourAnswersPage)
    When("the user clicks the continue button")
    NotificationCheckYourAnswersPage.clickSubmissionButton()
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
