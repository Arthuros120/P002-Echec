package chessMain

import kotlin.system.exitProcess

class Joueur (nom : String) {

    private val nom : String

    private val historique : MutableList<String>

    init {

        this.nom = nom

        historique = mutableListOf<String>("(Init)|")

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

            quit(question)

        }else{

            return questionBool("Il y a une erreur dans la saisi : $chaineLue \n\nRéponse non accept," +
                    " pouvez vous répondre par \"Y\" pour oui et \"n\" pour non:\n")

        }

        return null

    }

    fun questionString(question : String) : String {

        println(question)

        val chaineLue = readln()

        if (chaineLue.lowercase() == "!help"){

            println("--Doc--\nPour quitter la partie, saisir la commande quit. Ex:\n" +
                    "quit\n")

            return questionString(question)

        }else if (chaineLue.lowercase() == "!quit"){

            quit(question)

        }

        return chaineLue

    }

    private fun quit(question: String) {

        if (questionBool("Êtes vous sûr de vouloir quitter ?") == true){

            exitProcess(0)

        }else{

            questionBool(question)

        }

    }

}
