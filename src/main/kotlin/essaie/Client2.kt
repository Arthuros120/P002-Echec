package essaie

import org.zeromq.ZMQ

fun main() {
    val context = ZMQ.context(1)

    val socket = context.socket(ZMQ.REQ)
    println("connecting to hello world server...")
    socket.connect("tcp://localhost:5897")

    var plainRequest = "joueur2"

    var byteRequest = plainRequest.toByteArray()

    socket.send(byteRequest, 0)

    while (true) {

        val byteReply = socket.recv(0)

        var plainReply = String(byteReply, 0, byteReply.size - 1)

        println("Server : $plainReply")

        var Reply = readln().toByteArray()

        socket.send(Reply, 0)

    }
}