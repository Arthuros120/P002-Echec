package chessPieces

import chessMain.Equipe
import chessMain.Terrain



abstract class Piece(posY: Int, posX: Int, equipe: Equipe, symbole: String, name: String) : Action {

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

        setPosition(positionY, positionX)

        enJeux = true

    }

    private fun setPosition(posY: Int, posX: Int) {
        positionY = posY
        positionX = posX
        terrain.setPosition(this, posY, posX)
    }

    public fun getPosition(): String = "$positionY, $positionX"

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

    override fun seDeplacer(posY: Int, posX: Int) {

        if (peutSeDeplacer(posY, posX)) {

            val piece = terrain.getPosition(posY, posX)

            if (piece is Piece && piece !is Vide) {

                piece.enJeux = false
                terrain.addGraveyard(piece)
                equipe.getJoueur()?.addHistorique(positionY, positionX, symbole, posY, posX, piece.getSymbole())

            }else{

                equipe.getJoueur()?.addHistorique(positionY, positionX, getSymbole(), posY, posX, null)

            }

            terrain.setPosition(Vide(terrain.eqVide), positionY, positionX)
            setPosition(posY, posX)

        }
    }

    override fun peutSeDeplacer(posY: Int, posX: Int): Boolean {

        if ((posX < 0) || (posX > 7) || (posY < 0) || (posY > 7) || friend(posY, posX)) {

            return false

        }

        return true

    }

    fun friend(posY: Int, posX : Int) : Boolean{

        val entite = equipe.getTerrain().getPosition(posY, posX)

        if (entite != null) {
            if(entite.equipe == this.equipe){
                return true
            }
        }

        return false

    }
}
