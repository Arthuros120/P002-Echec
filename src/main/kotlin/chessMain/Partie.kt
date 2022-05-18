package chessMain

import error.*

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

        eqBlanc.getJoueur()?.send(terrain.visualisation())
        eqNoir.getJoueur()?.send(terrain.visualisation())

        eqBlanc.getJoueur()!!.receive()
        eqNoir.getJoueur()!!.receive()

        game()

    }

    private fun game(){

        while (true) {

            eqBlanc.getJoueur()?.send("A vous de jouer !")
            eqNoir.getJoueur()?.send("Au Blanc de jouer !")

            eqBlanc.getJoueur()!!.receive()
            eqNoir.getJoueur()!!.receive()

            var pieceSelectionString = eqBlanc.getJoueur()!!.questionStringCoord("Quelle pièces souhaitez vous jouer ?:", terrain, false)

            var pieceSelectionInt = stringToPiece(pieceSelectionString.toString())

            var piece = terrain.getPosition(pieceSelectionInt[0] , pieceSelectionInt[1])

            var pieceMouvementString = eqBlanc.getJoueur()!!.questionStringCoord("($piece)A quelle endroit voulez vous déplacer la pièce ?:", terrain, true)

            var pieceMouvementInt = stringToPiece(pieceMouvementString.toString())

            piece!!.seDeplacer(pieceMouvementInt[0], pieceMouvementInt[1])

            eqBlanc.getJoueur()?.send(terrain.visualisation())
            eqNoir.getJoueur()?.send(terrain.visualisation())

            eqBlanc.getJoueur()!!.receive()
            eqNoir.getJoueur()!!.receive()

            eqBlanc.getJoueur()?.send("Au Noir vous de jouer !")
            eqNoir.getJoueur()?.send("A vous de jouer !")

            eqBlanc.getJoueur()!!.receive()
            eqNoir.getJoueur()!!.receive()

            pieceSelectionString = eqNoir.getJoueur()!!.questionStringCoord("Quelle pièces souhaitez vous jouer ?:", terrain, false)

            pieceSelectionInt = stringToPiece(pieceSelectionString.toString())

            piece = terrain.getPosition(pieceSelectionInt[0] , pieceSelectionInt[1])

            pieceMouvementString = eqNoir.getJoueur()!!.questionStringCoord("($piece)A quelle endroit voulez vous déplacer la pièce ?:", terrain, true)

            pieceMouvementInt = stringToPiece(pieceMouvementString.toString())

            piece!!.seDeplacer(pieceMouvementInt[0], pieceMouvementInt[1])

            eqBlanc.getJoueur()?.send(terrain.visualisation())
            eqNoir.getJoueur()?.send(terrain.visualisation())

            eqBlanc.getJoueur()!!.receive()
            eqNoir.getJoueur()!!.receive()

        }

    }

    public fun teamChoice() {

        val jGagnantTirage = tirageCouleur()

        val jPerdantTirage : Int = if(jGagnantTirage == 0){
            1
        }else{
            0
        }

        joueurs[jGagnantTirage]!!.receive()
        val resTirage = joueurs[jGagnantTirage]?.questionBool("(${joueurs[jGagnantTirage]}) -> Voulez vous jouez les blanc ?")

        if (resTirage != null){

            if (resTirage){

                joueurs[jGagnantTirage]?.let { eqBlanc.addJoueur(it) }
                joueurs[jPerdantTirage]?.let { eqNoir.addJoueur(it) }

            }else {

                joueurs[jPerdantTirage]?.let { eqBlanc.addJoueur(it) }
                joueurs[jGagnantTirage]?.let { eqNoir.addJoueur(it) }

            }

            eqBlanc.getJoueur()?.send("${eqBlanc.getJoueur()} joue les Blancs\net ${eqNoir.getJoueur()} joue les Noirs")
            eqBlanc.getJoueur()!!.receive()
            eqNoir.getJoueur()!!.receive()
            eqNoir.getJoueur()?.send("${eqBlanc.getJoueur()} joue les Blancs\net ${eqNoir.getJoueur()} joue les Noirs")
            eqNoir.getJoueur()!!.receive()

        }else{

            throw ErreurTirage()

        }
    }

    public fun addJoueur(joueur: Joueur){

       if(joueurs[1] == null && joueurs[0] != joueur){

           joueurs[1] = joueur

           joueur.send("Bienvenue ${joueur}!")

           eqBlanc.getJoueur()?.send("${joueurs[0]} et ${joueurs[1]} que le duel commence !")
           eqNoir.getJoueur()?.send("${joueurs[0]} et ${joueurs[1]} que le duel commence !")

       }else if(joueurs[0] == joueur){

           throw JoueurIdentique()

       }else{

           throw TropDeJoueur()

       }

    }

    private fun tirageCouleur(): Int {

        if (joueurs[1] == null) {
            throw ManquesUnJoueur()
        }

        return (0..1).random()
    }

    private fun stringToPiece(pos : String) : Array<Int> {

        val posX : Int
        val posY : Int

        if (pos[0].uppercase() in letterToNum.keys) {
            posX = letterToNum[pos[0].uppercase()]!!
            posY = pos[2].digitToInt()
        }
        else {
            posX = letterToNum[pos[2].uppercase()]!!
            posY = pos[0].digitToInt()
        }

        return arrayOf(posY, posX)

    }
}