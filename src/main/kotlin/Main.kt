import chessMain.Joueur
import chessMain.Partie

fun main(args: Array<String>) {

    println("Lancement du jeu...\n" +
            "\"Affichage des règles\"\n" +
            "\n" +
            "Pour chaque commande qu\'il vous ait demandé une commande, \n" +
            "il existe une doc, pour y accéder, vous avez juste à écrire !help\n")

    val joueur1 = Joueur()

    val partie = Partie(joueur1)

    val joueur2 = Joueur()

    partie.addJoueur(joueur2)

    partie.start()


}