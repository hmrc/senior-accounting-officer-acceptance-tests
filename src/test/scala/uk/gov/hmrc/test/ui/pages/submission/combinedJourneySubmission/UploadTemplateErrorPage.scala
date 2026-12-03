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

package uk.gov.hmrc.test.ui.pages.submission.combinedJourneySubmission

import org.openqa.selenium.By
import org.openqa.selenium.support.ui.ExpectedConditions
import uk.gov.hmrc.test.ui.conf.TestConfiguration
import uk.gov.hmrc.test.ui.pages.CommonPage
import uk.gov.hmrc.test.ui.support.PageSupport.clickElement
import uk.gov.hmrc.test.ui.support.{PageSupport, SubmissionButtonSupport}

object UploadTemplateErrorPage extends CommonPage with SubmissionButtonSupport {
  override val pageUrl: String =
    s"${TestConfiguration.url("senior-accounting-officer-submission-frontend")}/notification-certificate/review-companies?page=0"

  override val pageTitle: String =
    "There is a problem with your submission template file - Senior Accounting Officer notification and certificate - GOV.UK"

  val pageHeadingText: String       = "There is a problem with your submission template file"
  val pageContentElement: By        = By.className("govuk-grid-column-two-thirds")
  val paragraph: By                 = By.className("govuk-body")
  val uploadUpdatedTemplateLink: By = By.cssSelector(".govuk-body a")

  def assertParagraphDescribesInvalidTemplateError(): Unit = {
    val expectedText =
      """The file you uploaded is not the Senior Accounting Officer notification and certificate submission template.
        |Download a submission template and read guidance on how to complete it (opens in new tab)""".stripMargin

    getParagraph(0) mustBe expectedText
  }

  def assertParagraphDescribesNoInformationTemplateError(): Unit = {
    val expectedText =
      """Your template does not contain any information.
        |Download a submission template and read guidance on how to complete it (opens in new tab)""".stripMargin

    getParagraph(0) mustBe expectedText
  }

  def assertParagraphDescribesTemplateDataErrors(): Unit = {
    val expectedText =
      """Review and correct the errors in your template before you upload another file. We only display the first 50 rows where there is an error. Read guidance on how to complete the submission template (opens in new tab)""".stripMargin

    getParagraph(0) mustBe expectedText
  }

  def clickDownloadTemplateAndReadGuidanceLink(): Unit = {
    clickElement(uploadUpdatedTemplateLink)
    fluentWait.until(ExpectedConditions.numberOfWindowsToBe(2))
  }

  private def getParagraph(paragraphIndex: Int): String = {
    fluentWait
      .until(ExpectedConditions.visibilityOfElementLocated(pageContentElement))
      .findElements(paragraph)
      .get(paragraphIndex)
      .getText
  }
}
