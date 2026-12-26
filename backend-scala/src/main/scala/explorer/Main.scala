package explorer

import cats.effect.{IO, IOApp}
import com.comcast.ip4s.*
import io.circe.generic.auto.*
import io.circe.syntax.*
import org.http4s.*
import org.http4s.circe.*
import org.http4s.dsl.io.*
import org.http4s.ember.server.*

case class HealthResponse(status: String)

object Main extends IOApp.Simple:

  private val routes = HttpRoutes.of[IO]:
    case GET -> Root / "health" =>
      Ok(HealthResponse("ok").asJson)

  private val httpApp = routes.orNotFound

  override def run: IO[Unit] =
    EmberServerBuilder
      .default[IO]
      .withHost(ipv4"127.0.0.1")
      .withPort(port"8080")
      .withHttpApp(httpApp)
      .build
      .use(_ => IO.never)
      