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

<<<<<<<< HEAD:src/test/scala/uk/gov/hmrc/test/ui/pages/submission/combinedJourneySubmission/ConfirmNotificationPage.scala
package uk.gov.hmrc.test.ui.pages.submission.combinedJourneySubmission

import uk.gov.hmrc.test.ui.conf.TestConfiguration
import uk.gov.hmrc.test.ui.pages.CommonPage
import uk.gov.hmrc.test.ui.support.SubmissionButtonSupport

object ConfirmNotificationPage extends CommonPage with SubmissionButtonSupport {
  override val pageUrl: String =
    s"${TestConfiguration.url("senior-accounting-officer-submission-frontend")}/notification-certificate/confirm-notification"
  override val pageTitle: String =
    "Confirm your notification - Submit a notification and certificate - Senior Accounting Officer notification and certificate - GOV.UK"
========
package uk.gov.hmrc.test.ui.adt

enum CombinedJourneyTaskListSection {
  case ProvideSaoDetails, UploadSubmissionTemplate, SubmitNotification, SubmitCertificate
>>>>>>>> main:src/test/scala/uk/gov/hmrc/test/ui/adt/CombinedJourneyTaskListSection.scala
}
