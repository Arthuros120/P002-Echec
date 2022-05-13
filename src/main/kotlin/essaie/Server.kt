package essaie

import org.zeromq.ZMQ

fun main() {
    val context = ZMQ.context(1)
    val context2 = ZMQ.context(1)

    val socket = context.socket(ZMQ.REP)
    val socket2 = context2.socket(ZMQ.REP)
    println("Starting the server...")

    println("oé")

    socket.bind("tcp://*:5898")
    socket2.bind("tcp://*:5897")

    while (true) {

        // Communique avec le 1er

        val rawRequest = socket.recv(0)
        print(String(rawRequest, 0, rawRequest.size))
        if (String(rawRequest, 0, rawRequest.size) == "joueur1") {
            var send = "Salut joueur 1 (y/n) : ".toByteArray()

            send[send.size - 1] = 0

            socket.send(send, 0)

            val rawRequest = socket.recv(0)
            if (String(rawRequest, 0, rawRequest.size) == "y") {
                socket.send("Ok joueur 1 ".toByteArray(), 0)
            } else {
                socket.receiveTimeOut
            }
        }

        val rawRequest2 = socket2.recv(0)

        if (String(rawRequest2, 0, rawRequest.size) == "joueur2") {
            socket2.send("Salut joueur 2 (y/n) : ".toByteArray(), 0)
            val rawRequest2 = socket2.recv(0)
            if (String(rawRequest2, 0, rawRequest2.size) == "y") {
                socket.send("Ok joueur 2 ".toByteArray(), 0)
            } else {
                socket.receiveTimeOut
            }
        }

    }
}