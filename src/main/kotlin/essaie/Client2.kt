package essaie

import org.zeromq.ZMQ

fun main() {
    val context = ZMQ.context(1)

    val socket = context.socket(ZMQ.REQ)
    println("connecting to hello world server...")
    socket.connect("tcp://localhost:5898")

    while (true) {
        var plainRequest = "Hellov2 "

        var byteRequest = plainRequest.toByteArray()

        byteRequest[byteRequest.size - 1] = 0

        val stringInput = readLine()
        if (stringInput == "y") {
            println("sending request $plainRequest")
            socket.send(byteRequest, 0)
        }
        else {
            break
        }

        val byteReply = socket.recv(0)

        var plainReply = String(byteReply, 0, byteReply.size - 1)

        println("Received reply $plainReply")


    }
}