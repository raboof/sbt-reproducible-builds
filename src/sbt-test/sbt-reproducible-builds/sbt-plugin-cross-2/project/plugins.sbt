sys.props.get("plugin.version") match {
  case Some(x) => addSbtPlugin("net.bzzt" % "sbt-reproducible-builds" % sys.props("plugin.version"))
  case _       => addSbtPlugin("net.bzzt" % "sbt-reproducible-builds" % "0.37")
//  case _       => sys.error("""|The system property 'plugin.version' is not defined.
//                               |Specify this property using the scriptedLaunchOpts -D.""".stripMargin)
}
