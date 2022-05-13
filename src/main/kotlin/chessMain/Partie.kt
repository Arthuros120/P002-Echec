package chessMain

import chessPieces.Piece
import chessPieces.Vide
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

        letterToNum = mapOf("A" to 0, "B" to 1, "C" to 2, "D" to 3, "E" to 4, "F" to 5, "G" to 6, "H" to 7)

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

            var pieceSelectionString = eqBlanc.getJoueur()!!.questionStringCoord("Quelle pièces souhaitez vous jouer ?:", terrain)

            var pieceSelectionInt = stringToPiece(pieceSelectionString.toString())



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
            posY = pos[2].digitToInt()-1
        }
        else {
            posX = letterToNum[pos[2].uppercase()]!!
            posY = pos[0].digitToInt()-1
        }

        return arrayOf(posX,posY)
    }

    fun previsualisation(piece: Piece,posX : Int, posY : Int) {
        var nouvterrain = terrain

        val red = "\u001b[31m"
        val reset = "\u001b[0m"

        if (terrain.getPosition(posX, posY) is Piece && terrain.getPosition(posX, posY) !is Vide) {
            piece.setSymbole(red+piece.getSymbole()+reset)
            terrain.getPosition(posX, posY)!!.setSymbole(red+terrain.getPosition(posX, posY)!!.getSymbole()+reset)
        }

        piece.seDeplacer(posX, posY)

        nouvterrain.visualisation()
    }

}
