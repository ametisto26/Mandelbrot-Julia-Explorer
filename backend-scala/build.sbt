val scala3Version = "3.10.1"
val http4sVersion = "0.23.39"
val circeVersion = "0.14.17"

lazy val root = project
  .in(file("."))
  .settings(
    name := "mandelbrot-julia-scala",
    version := "0.1.0-SNAPSHOT",

    scalaVersion := scala3Version,

    libraryDependencies ++= Seq(
      // HTTP server
      "org.http4s" %% "http4s-ember-server" % http4sVersion,
      "org.http4s" %% "http4s-dsl" % http4sVersion,

      // JSON
      "org.http4s" %% "http4s-circe" % http4sVersion,
      "io.circe" %% "circe-generic" % circeVersion,

      // Test
      "org.scalameta" %% "munit" % "1.3.7" % Test
    )

  )
