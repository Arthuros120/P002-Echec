package chessMain

import error.ManquesUnJoueur
import error.TropDeJoueur

class Partie(joueur : Joueur) {

    private val joueurs : Array<Joueur?> = arrayOfNulls<Joueur>(2)
    private val vainqueur : Joueur? = null
    private val perdant : Joueur? = null
    private val terrain : Terrain

    init {

        joueurs[0] = joueur

        terrain = Terrain(this)

    }

    public  fun addJoueur(joueur: Joueur){

       if(joueurs[1] == null){
           joueurs[1] = joueur
       }else{
           throw TropDeJoueur()
       }

    }

    public fun tirageCouleur() : Joueur? {

        if(joueurs[1] == null){
            throw ManquesUnJoueur()
        }

        val alea = (0..1).random()

        return joueurs[alea]
    }

}
