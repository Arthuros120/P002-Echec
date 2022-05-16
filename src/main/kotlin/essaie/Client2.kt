package essaie

import org.zeromq.ZMQ

fun main() {
    val context = ZMQ.context(1)

    val socket = context.socket(ZMQ.REQ)
    println("connecting to hello world server...")
    socket.connect("tcp://localhost:5897")

    while (true) {


        var plainRequest = "joueur2"

        var byteRequest = plainRequest.toByteArray()

        socket.send(byteRequest, 0)

        val byteReply = socket.recv(0)

        var plainReply = String(byteReply, 0, byteReply.size - 1)

        println("Received reply $plainReply")

    }
}