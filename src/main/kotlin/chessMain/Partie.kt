package chessMain

import error.*
import org.zeromq.ZMQ.sleep

class Partie(joueur : Joueur) {

    private val joueurs : Array<Joueur?> = arrayOfNulls<Joueur>(2)

    private val vainqueur : Joueur? = null
    private val perdant : Joueur? = null

    private val eqBlanc : Equipe
    private val eqNoir : Equipe

    private val terrain : Terrain

    private val letterToNum : Map<String, Int>

    init {

        joueurs[0] = joueur

        joueur.send("Bienvenue ${joueur}!")

        terrain = Terrain()

        eqBlanc = Equipe(true, terrain)
        eqNoir = Equipe(false, terrain)

        letterToNum = mapOf("A" to 1, "B" to 2, "C" to 3, "D" to 4, "E" to 5, "F" to 6, "G" to 7, "H" to 8)

    }

    public fun start() {

        teamChoice()

        eqBlanc.init()
        eqNoir.init()

        joueurs.forEach{it!!.send(terrain.visualisation())}

        game()

    }

    private fun game(){

        while (true) {

            println("(Blanc): A vous de jouez !")

            var pieceSelectionString = eqBlanc.getJoueur()!!.questionStringCoord("Quelle pièces souhaitez vous jouer ?:", terrain, false)

            var pieceSelectionInt = stringToPiece(pieceSelectionString.toString())

            println(pieceSelectionString.toString())

            var piece = terrain.getPosition(pieceSelectionInt[0] , pieceSelectionInt[1])

            var pieceMouvementString = eqBlanc.getJoueur()!!.questionStringCoord("($piece)A quelle endroit voulez vous déplacer la pièce ?:", terrain, true)

            var pieceMouvementInt = stringToPiece(pieceMouvementString.toString())

            piece!!.seDeplacer(pieceMouvementInt[0], pieceMouvementInt[1])

            println(terrain.visualisation())

        }

    }

    public fun teamChoice() {

        val jGagnantTirage = tirageCouleur()

        val jPerdantTirage : Int = if(jGagnantTirage == 0){
            1
        }else{
            0
        }

        val resTirage = joueurs[jGagnantTirage]?.questionBool("(${joueurs[jGagnantTirage]}) -> Voulez vous jouez les blanc ?")

        if (resTirage != null){

            if (resTirage){

                joueurs[jGagnantTirage]?.let { eqBlanc.addJoueur(it) }
                joueurs[jPerdantTirage]?.let { eqNoir.addJoueur(it) }

            }else {

                joueurs[jPerdantTirage]?.let { eqBlanc.addJoueur(it) }
                joueurs[jGagnantTirage]?.let { eqNoir.addJoueur(it) }

            }

            joueurs.forEach { it!!.send("${eqBlanc.getJoueur()} joue les blanc\net ${eqNoir.getJoueur()} joue les noir")}

        }else{

            throw ErreurTirage()

        }
    }

    public fun addJoueur(joueur: Joueur){

       if(joueurs[1] == null && joueurs[0] != joueur){

           joueurs[1] = joueur

           joueur.send("Bienvenue ${joueur}!")

           println("aled")
           joueurs.forEach { it!!.receive() }
           println("oskour")

           joueurs.forEach { it!!.send("${joueurs[0]} et ${joueurs[1]} que le duel commence !")}

       }else if(joueurs[0] == joueur){

           throw JoueurIdentique()

       }else{

           throw TropDeJoueur()

       }

    }

    public fun tirageCouleur() : Int {

        if(joueurs[1] == null){
            throw ManquesUnJoueur()
        }

        val alea = (0..1).random()

        return alea
    }

    fun stringToPiece(pos : String) : Array<Int> {
        var posX : Int
        var posY : Int

        if (pos[0].uppercase() in letterToNum.keys) {
            posX = letterToNum[pos[0].uppercase()]!!
            posY = pos[2].digitToInt()
        }
        else {
            posX = letterToNum[pos[2].uppercase()]!!
            posY = pos[0].digitToInt()
        }

        return arrayOf(posX,posY)
    }

}
