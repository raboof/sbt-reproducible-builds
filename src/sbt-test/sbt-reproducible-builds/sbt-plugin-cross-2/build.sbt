import net.bzzt.reproduciblebuilds.ReproducibleBuildsPlugin.ReproducibleBuilds

organization := "net.bzzt"
name := "my-cross-sbt-plugin"

addSbtPlugin("com.github.sbt" % "sbt2-compat" % "0.2.0")

crossScalaVersions := Seq("3.9.0", "2.12.20")

(pluginCrossBuild / sbtVersion) := {
  scalaBinaryVersion.value match {
    case "2.12" => "1.9.0"
    case _      => "2.1.0"
  }
}

enablePlugins(SbtPlugin)
enablePlugins(ReproducibleBuildsPlugin)

ThisBuild / publishTo := Some(
  MavenCache("local-maven", file(s"expected_${(pluginCrossBuild / sbtBinaryVersion).value}"))
)
