/*
 * Copyright 2023 HM Revenue & Customs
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

package uk.gov.hmrc.agentpermissions.model.accessgroups

import play.api.libs.json.*
import uk.gov.hmrc.agentpermissions.model.{Arn, Service}
import uk.gov.hmrc.agentpermissions.models.GroupId

import java.time.LocalDateTime

case class TaxGroup(
  id: GroupId,
  arn: Arn,
  groupName: String,
  created: LocalDateTime,
  lastUpdated: LocalDateTime,
  createdBy: AgentUser,
  lastUpdatedBy: AgentUser,
  teamMembers: Set[AgentUser],
  service: String, // Nice to use Service but want flexibility for Trusts
  automaticUpdates: Boolean,
  excludedClients: Set[Client]
) extends AccessGroup

object TaxGroup {
  def vatGroupKey(service: String): String =
    if service == Service.VatSupp.id then Service.Vat.id else service

  def serviceGroupKey(service: String): String =
    if service.contains("HMRC-TERS") then "HMRC-TERS"
    else if service.contains("HMRC-CBC") then "HMRC-CBC"
    else if service.contains("HMRC-MTD-IT") then "HMRC-MTD-IT"
    else vatGroupKey(service)

  given OFormat[TaxGroup] = Json.format[TaxGroup]
}
