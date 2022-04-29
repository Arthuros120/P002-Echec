package chessPieces

import chessMain.Equipe

class Roi(posX : Int, posY : Int, equipe : Equipe, symbole : String, name : String) : Piece(posX, posY, equipe, symbole, name)  {

    var posX : Int
    var posY : Int

    init {
        this.posX = posX
        this.posY = posY
    }

    override fun seDeplacer(posX: Int, posY: Int) {
        TODO("Not yet implemented")
    }

    override fun peutSeDeplacer(posX: Int, posY: Int): Boolean {
        if ((this.posX - posX in arrayOf(-1,0,1)) && (this.posY - posY in arrayOf(-1,0,1)) && (!pieceTrajectoire(posX,posY))) {
            return super.peutSeDeplacer(posX, posY)
        }
        return false
    }

    override fun pieceTrajectoire(posX: Int, posY: Int): Boolean {
        if (terrain.getPosition(posX,posY) is Piece) {
            return true
        }
        return false
    }

}
