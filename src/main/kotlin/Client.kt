import org.zeromq.ZMQ

fun send(socket : ZMQ.Socket, msg : String) {

    var byteRequest = msg.toByteArray()

    socket.send(byteRequest, 0)
}

fun receive(socket : ZMQ.Socket) : String {

    val byteReply = socket.recv(0)

    return String(byteReply, 0, byteReply.size)

}

fun main() {

    print(
        "Bienvenue dans ce jeux d'Échec en ligne" +
        "Lancement du jeu...\n" +
        "\"Affichage des règles\"\n" +
        "\n" +
        "Pour chaque commande qu\'il vous ait demandé une commande, \n" +
        "il existe une doc, pour y accéder, vous avez juste à écrire !help\n" +
                "\n" + "Veuillez saisir l'adresse ip du serveur$ "
    )

    val ip = readln()

    println("Vous avez sélectionner $ip comme adresse.")

    print("Quelle est le port d'accès du serveur: $ip:$ ")

    val port = readln()

    val context = ZMQ.context(1)

    val socket = context.socket(ZMQ.REQ)

    println("Connexion au serveur: $ip:$port")

    socket.connect("tcp://$ip:$port")

    println("Test de connexion ...")

    send(socket, "testClientToServer")

    println("Connexion réussite !")

    while (true) {

        val plainReply = receive(socket)

        println(plainReply)

        val reply = readln()

        send(socket, reply)

    }
}