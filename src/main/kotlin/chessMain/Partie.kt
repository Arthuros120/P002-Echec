package chessMain

import error.*

class Partie(joueur : Joueur) {

    private val joueurs : Array<Joueur?> = arrayOfNulls<Joueur>(2)

    private val vainqueur : Joueur? = null
    private val perdant : Joueur? = null

    private val eqBlanc : Equipe
    private val eqNoir : Equipe

    private val terrain : Terrain

    init {

        joueurs[0] = joueur

        println("Bienvenue ${joueur}!")

        terrain = Terrain()

        eqBlanc = Equipe(true, terrain)
        eqNoir = Equipe(false, terrain)

    }

    public fun start() {

        teamChoice()

        eqBlanc.init()
        eqNoir.init()

        println(terrain.visualisation())

        game()

    }

    private fun game(){

        while (true) {

            println("(Blanc): A vous de jouez !")

            var pieceSelectionString = eqBlanc.getJoueur()!!.questionStringCoord("Quelle pièces souhaitez vous jouer ?:")

            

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

            println("${eqBlanc.getJoueur()} joue les blanc\net ${eqNoir.getJoueur()} joue les noir")

        }else{

            throw ErreurTirage()

        }
    }

    public fun addJoueur(joueur: Joueur){

       if(joueurs[1] == null && joueurs[0] != joueur){

           joueurs[1] = joueur

           println("Bienvenue ${joueur}!")

           println("${joueurs[0]} et ${joueurs[1]} que le duel commence !")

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

}
