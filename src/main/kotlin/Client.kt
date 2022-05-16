import org.zeromq.ZMQ

fun main() {
    val context = ZMQ.context(1)

    val socket = context.socket(ZMQ.REQ)
    socket.connect("tcp://localhost:5897")

    var plainRequest = "joueur1"

    var byteRequest = plainRequest.toByteArray()

    socket.send(byteRequest, 0)

    while (true) {

        val byteReply = socket.recv(0)

        var plainReply = String(byteReply, 0, byteReply.size - 1)

        println(plainReply)

        var reply = readln()

        var bytereply = reply.toByteArray()

        socket.send(bytereply,0)

    }
}