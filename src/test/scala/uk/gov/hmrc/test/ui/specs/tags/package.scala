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

import org.scalatest.Tag

package object tags {
  object ZapTests            extends Tag("ZapTests")
  object SubmissionUITests   extends Tag("SubmissionUITests")
  object SoloTests           extends Tag("SoloTests")
  object RegistrationUITests extends Tag("RegistrationUITests")
  object CertificateUITests  extends Tag("CertificateUITests")
  object NotificationUITests extends Tag("NotificationUITests")
  object CombinedUITests     extends Tag("CombinedUITests")
}
