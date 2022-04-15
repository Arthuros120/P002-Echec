package chessPieces

import chessMain.Equipe
import chessMain.Terrain

abstract class Piece(posX : Int, posY : Int, equipe : Equipe, symbole : String, name : String) {

    protected var positionX : Int
    protected var positionY : Int

    protected var enJeux : Boolean

    protected val symbole : String
    protected val name : String

    protected val equipe : Equipe
    protected val terrain : Terrain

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

    public fun getPosition() : String = "$positionX,$positionY"

    public override fun toString() : String = "$symbole : $name"


}