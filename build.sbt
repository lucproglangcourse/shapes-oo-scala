name := "shapes-oo-scala"

version := "0.5"

libraryDependencies ++= Seq(
  "org.creativescala"    %% "doodle"            % "0.34.0",
  "org.scalameta" %% "munit" % "1.2.4" % Test
)

enablePlugins(ScraiPlugin)
