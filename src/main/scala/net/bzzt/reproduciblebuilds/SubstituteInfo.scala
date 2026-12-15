/*
 * Copyright 2017-2026 Arnout Engelen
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

package net.bzzt.reproduciblebuilds

case class SubstituteInfo(
    organization: String,
    packageName: String,
    version: String,
    crossPaths: Boolean,
    sbtPlugin: Boolean,
    scalaBinaryVersion: String,
    sbtVersion: String
) {
  def module: String =
    // TODO this should likely be more fine-grained
    // and take into account the classifier
    if (sbtPlugin && sbtVersion.startsWith("2"))
      packageName + "_sbt2_3"
    else
      packageName
  def attributes: Map[String, String] =
    if (sbtPlugin && sbtVersion.startsWith("2"))
      Map.empty
    else
      (if (crossPaths) Map("scalaVersion" -> scalaBinaryVersion) else Map.empty) ++
        (if (sbtPlugin) Map("sbtVersion" -> sbtVersion) else Map.empty)
}
