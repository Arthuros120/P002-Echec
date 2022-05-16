package chessMain

import chessPieces.Piece
import chessPieces.Vide
import kotlin.system.exitProcess

class Joueur () {

    private val nom : String

    private val historique : MutableList<String>

    private val letterToNum : Map<String, Int>

    init {

        val reponseBool = questionBool("Voulez vous jouer une partie ?")

        if (reponseBool != null && reponseBool){

            nom = questionStringExit("Quelle est votre nom ?:")

        }else{

            nom = quitString("Voulez vous jouer une partie ?")

            throw Exception("Critical Error")

        }

        historique = mutableListOf<String>("(Init)|")

        letterToNum = mapOf("A" to 1, "B" to 2, "C" to 3, "D" to 4, "E" to 5, "F" to 6, "G" to 7, "H" to 8)

    }

    override fun toString(): String = nom

    fun questionBool(question : String) : Boolean? {

        println("$question(Y/n)")

        val chaineLue = readln()

        if (chaineLue == "Y"){

            return true

        }else if (chaineLue.lowercase() == "n"){

            return false

        }else if (chaineLue.lowercase() == "!help"){

            println("--Doc--\nPour quitter la partie, saisir la commande quit. Ex:\n" +
                    "quit\n")

            return questionBool(question)

        }else if (chaineLue.lowercase() == "!quit"){

            quitBool(question)

        }else{

            return questionBool("Il y a une erreur dans la saisi : $chaineLue \n\nRéponse non accept," +
                    " pouvez vous répondre par \"Y\" pour oui et \"n\" pour non:\n")

        }

        return null

    }

    fun questionStringExit(question : String) : String {

        println(question)

        val chaineLue = readln()

        if (chaineLue.lowercase() == "!help"){

            println("--Doc--\nPour quitter la partie, saisir la commande quit. Ex:\n" +
                    "quit\n")

            return questionStringExit(question)

        }else if (chaineLue.lowercase() == "!quit"){

            quitString(question)

        }else if (chaineLue.replace("\\s+".toRegex(), "") == ""){

            println("Réponse incorrect: $chaineLue")

            return questionStringExit(question)

        }

        return chaineLue

    }

    fun questionStringCoord(question: String, terrain: Terrain, deplacement: Boolean): Any {

        println(question)

        val chaineLue = readln()

        if (chaineLue.lowercase() == "!help"){

            println("--Doc--\n" +
                    "Pour séléctionner le pion, il suffit de donner ces coordonnées \n" +
                    "séparer d une virgule en commencant par la lettre. Ex:\n" +
                    "e,5\n" +
                    "\n" +
                    "Pour visualiser le terrrain, saisir la commande visualiser. Ex:\n" +
                    "visualiser\n" +
                    "\n" +
                    "Pour quitter la partie, saisir la commande quit. Ex:\n" +
                    "!quit")

            return questionStringCoord(question, terrain, deplacement)

        }else if (chaineLue.lowercase() == "!quit"){

            quitString(question)

        }else if (chaineLue.replace("\\s+".toRegex(), "") == ""){

            println("Réponse incorrect: $chaineLue")

            return questionStringCoord(question, terrain, deplacement)

        }else if(chaineLue.replace("\\s+".toRegex(), "").length != 3){

            println("Réponse incorrect le message fait plus de 3 caractère: $chaineLue")

            return questionStringCoord(question, terrain, deplacement)

        }

        // verifier les lettre et chiffre les bornes !

        val x = stringToPiece(chaineLue)[0]
        val y = stringToPiece(chaineLue)[1]
        val piece = terrain.getPosition(x, y)

        if (piece is Vide && !deplacement){

            println("Ceci est une case vide: $chaineLue, ($x, $y)")

            return questionStringCoord(question, terrain, deplacement)

        }

        if (piece!!.getEquipe().getJoueur() != this && !deplacement){

            println("Ceci n'est pas votre pièces: $chaineLue")

            return questionStringCoord(question, terrain, deplacement)

        }

        if (questionBool("Vous avez sélectionner le ${terrain.getPosition(x, y)!!.getName()} en ${chaineLue[0]}${chaineLue[2]} ?") != true) {

            return questionStringExit(question)

        }

        return chaineLue

    }

    private fun quitBool(question: String): Boolean? {

        if (questionBool("Êtes vous sûr de vouloir quitter ?") == true){

            exitProcess(0)

        }else{

            return questionBool(question)

        }

    }

    private fun quitString(question: String) : String {

        if (questionBool("Êtes vous sûr de vouloir quitter ?") == true){

            exitProcess(0)

        }else{

            return questionStringExit(question)

        }

    }

    fun stringToPiece(pos : String) : Array<Int> {
        var posX : Int
        var posY : Int

        if (pos[0].uppercase() in letterToNum.keys) {
            posX = letterToNum[pos[0].uppercase()]!!
            posY = pos[2].digitToInt()        }
        else {
            posX = letterToNum[pos[2].uppercase()]!!
            posY = pos[0].digitToInt()
        }

        return arrayOf(posX,posY)
    }

}
