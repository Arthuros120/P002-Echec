import chessMain.Joueur
import chessMain.Partie

fun main() {

    println("Démarrage serveur")

    val joueur1 = Joueur("5897")

    val partie = Partie(joueur1)

    val joueur2 = Joueur("5898")

    partie.addJoueur(joueur2)

    partie.start()


}