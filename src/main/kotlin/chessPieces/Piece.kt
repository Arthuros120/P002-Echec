package chessPieces

import chessMain.Equipe
import chessMain.Terrain

abstract class Piece(posX: Int, posY: Int, equipe: Equipe, symbole: String, name: String) : Action {

    protected var positionX: Int
    protected var positionY: Int

    protected var enJeux: Boolean

    protected var symbole: String
    protected val name: String

    protected val equipe: Equipe
    protected val terrain: Terrain

    init {

        positionX = posX
        positionY = posY

        this.symbole = symbole
        this.name = name

        this.equipe = equipe
        terrain = equipe.getTerrain()

        setPosition(positionX, positionY)

        enJeux = true

    }

    private fun setPosition(posX: Int, posY: Int) {
        terrain.setPosition(this, posX, posY)
    }

    public fun getPosition(): String = "$positionX,$positionY"

    public override fun toString(): String = "$symbole : $name"

    @JvmName("getSymbole1")
    public fun getSymbole(): String {
        return symbole
    }

    @JvmName("getEquipe1")
    public fun getEquipe(): Equipe {
        return equipe
    }

    @JvmName("setSymbole1")
    fun setSymbole(symbole : String) {
        this.symbole = symbole
    }

    @JvmName("getName1")
    public fun getName() : String = name

    override fun seDeplacer(posX: Int, posY: Int) {
        println(peutSeDeplacer(posX, posY))
        if (peutSeDeplacer(posX, posY)) {
            var piece = terrain.getPosition(posX, posY)
            if (piece is Piece && piece !is Vide) {
                terrain.addGraveyard(piece)
                piece.enJeux = false
            }
            setPosition(posX, posY)
        }
    }

    override fun peutSeDeplacer(posX: Int, posY: Int): Boolean {

        if ((posX < 0) || (posX > 7) || (posY < 0) || (posY > 7) || friend(posX, posY)) {

            println("error: Not in case or Friend")

            return false

        }

        return true

    }

    fun friend(posX : Int, posY: Int) : Boolean{

        val entite = equipe.getTerrain().getPosition(posX, posY)

        if (entite != null) {
            if(entite.equipe == this.equipe){
                return true
            }
        }

        println("error Friend")

        return false

    }
}
