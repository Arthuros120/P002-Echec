package essaie

import org.zeromq.ZMQ

fun main() {
    val context = ZMQ.context(1)

    val socket = context.socket(ZMQ.REQ)
    println("connecting to hello world server...")
    socket.connect("tcp://localhost:5897")

    for (i in 1..10) {
        var plainRequest = "Hello "

        var byteRequest = plainRequest.toByteArray()

        byteRequest[byteRequest.size - 1] = 0

        println("sending request $i $plainRequest")
        socket.send(byteRequest, 0)

        val byteReply = socket.recv(0)

        var plainReply = String(byteReply, 0, byteReply.size - 1)

        println("Received reply $plainReply")


    }
}