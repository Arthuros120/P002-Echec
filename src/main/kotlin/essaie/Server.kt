package essaie

import org.zeromq.ZMQ

fun main() {
    val context = ZMQ.context(1)

    val socket = context.socket(ZMQ.REP)
    val socket2 = context.socket(ZMQ.REP)
    println("Starting the server...")

    socket.bind("tcp://*:5898")
    socket2.bind("tcp://*:5897")

    println("oé")

    while (true) {

        // Communique avec le 1er

        var rawReply = "YO user 1".toByteArray()

        rawReply[rawReply.size - 1] = 0

        socket.send(rawReply, 0)



        /*
        val rawRequest = socket.recv(0)
        val rawRequest2 = socket2.recv(0)

        val cleanRequest = String(rawRequest, 0, rawRequest.size - 1)
        println("Request received : $cleanRequest")

        val cleanRequest2 = String(rawRequest2, 0, rawRequest2.size - 1)
        println("Request received : $cleanRequest2")

        var plainReply = "World "

        var rawReply = plainReply.toByteArray()

        rawReply[rawReply.size - 1] = 0

        socket.send(rawReply, 0)
        socket2.send(rawReply, 0)
        */
    }
}