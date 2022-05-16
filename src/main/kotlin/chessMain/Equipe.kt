package chessMain

import chessPieces.*
import error.DejaJoueur

class Equipe(color : Boolean, terrain : Terrain) {

    private var joueur : Joueur? = null
    private val terrain : Terrain

    private val pieces : Array<Piece?> = arrayOfNulls<Piece>(16)

    private val color: Boolean

    private val echec : Boolean = false

    init {

        this.terrain = terrain

        this.color = color

        

    }

    fun init(){

        if (!color){

            pieces[0] = Tour(1,1, this, "♖", "Tour")
            pieces[1] = Cavalier(1, 2, this, "♘", "Cavalier")
            pieces[2] = Fou(1, 3, this, "♗", "Fou")
            pieces[3] = Reine(1, 4, this, "♕", "Reine")
            pieces[4] = Roi(1, 5, this, "♔", "Roi")
            pieces[5] = Fou(1, 6, this, "♗", "Fou")
            pieces[6] = Cavalier(1, 7, this, "♘", "Cavalier")
            pieces[7] = Tour(1,8, this, "♖", "Tour")

            pieces[8] =  Pion(2,1, this, "♗", "Pion")
            pieces[9] =  Pion(2,2, this, "♗", "Pion")
            pieces[10] = Pion(2,3, this, "♗", "Pion")
            pieces[11] = Pion(2,4, this, "♗", "Pion")
            pieces[12] = Pion(2,5, this, "♗", "Pion")
            pieces[13] = Pion(2,6, this, "♗", "Pion")
            pieces[14] = Pion(2,7, this, "♗", "Pion")
            pieces[15] = Pion(2,8, this, "♗", "Pion")

        }else{

            pieces[0] = Tour(8,1, this, "♜", "Tour")
            pieces[1] = Cavalier(8, 2, this, "♞", "Cavalier")
            pieces[2] = Fou(8, 3, this, "♝", "Fou")
            pieces[3] = Reine(8, 4, this, "♛", "Reine")
            pieces[4] = Roi(8, 5, this, "♚", "Roi")
            pieces[5] = Fou(8, 6, this, "♝", "Fou")
            pieces[6] = Cavalier(8, 7, this, "♞", "Cavalier")
            pieces[7] = Tour(8,8, this, "♜", "Tour")

            pieces[8] =  Pion(7,1, this, "♟", "Pion")
            pieces[9] =  Pion(7,2, this, "♟", "Pion")
            pieces[10] = Pion(7,3, this, "♟", "Pion")
            pieces[11] = Pion(7,4, this, "♟", "Pion")
            pieces[12] = Pion(7,5, this, "♟", "Pion")
            pieces[13] = Pion(7,6, this, "♟", "Pion")
            pieces[14] = Pion(7,7, this, "♟", "Pion")
            pieces[15] = Pion(7,8, this, "♟", "Pion")

        }

    }

    public fun addJoueur(joueur: Joueur){
        if (this.joueur == null) {

            this.joueur = joueur

        }else{

            throw DejaJoueur()

        }

    }

    public fun getColor() : Boolean = color

    public fun getTerrain() : Terrain = terrain

    public fun getJoueur() : Joueur? = joueur

    fun getEchec() : Boolean = echec

}
