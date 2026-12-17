ThisBuild / scalaVersion := "3.10.0"

val zioVersion = "2.1.28"

lazy val core = project.in(file("core")).settings(
    name := "uiglue",
    Compile / packageSrc / publishArtifact := true,
    libraryDependencies ++= Seq(
      "dev.zio" %% "zio" % zioVersion,
      "dev.zio" %% "zio-streams" % zioVersion,
      "org.scala-js" %% "scala-js-macrotask-executor" % "1.1.1",
      "io.github.cquiroz" %% "scala-java-time" % "2.11.0"
    )
  ).enablePlugins(ScalaJSPlugin)

lazy val examples = project.in(file("examples")).settings(
  name := "Examples",
  publish / skip := true,
  Compile / scalaJSUseMainModuleInitializer := true,
  libraryDependencies ++= Seq(
    "org.scala-js" %% "scalajs-dom" % "2.8.1",
    "com.github.japgolly.scalajs-react"  %% "core" % "2.1.3"
  )
).dependsOn(LocalProject("core")).enablePlugins(ScalaJSPlugin)
