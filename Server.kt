import com.sun.net.httpserver.HttpServer
import java.net.InetSocketAddress
import java.nio.file.Files
import java.io.File

fun main() {

    // ★ここは「8081」(半角) だけ！
    val server = HttpServer.createval server = HttpServer.create(InetSocketAddress("127.0.0.1", 8081), 0)S

    // / にアクセスされたら index.html を返す
    server.createContext("/") { exchange ->
        val bytes = Files.readAllBytes(File("web/index.html").toPath())
        exchange.sendResponseHeaders(200, bytes.size.toLong())
        exchange.responseBody.use { it.write(bytes) }
    }

    // /style.css にアクセスされたら style.css を返す
    server.createContext("/style.css") { exchange ->
        val bytes = Files.readAllBytes(File("web/style.css").toPath())
        exchange.sendResponseHeaders(200, bytes.size.toLong())
        exchange.responseBody.use { it.write(bytes) }
    }

    server.start()
    println("swadyBBS server running!")
    println("http://localhost:8081/")
}