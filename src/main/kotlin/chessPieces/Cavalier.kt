package chessPieces

import chessMain.Equipe

class Cavalier(posX : Int, posY : Int, equipe : Equipe, symbole : String, name : String) : Piece(posX, posY, equipe, symbole, name) {

    var posX : Int
    var posY : Int

    init {
        this.posX = posX
        this.posY = posY
    }

    override fun peutSeDeplacer(posX : Int, posY : Int): Boolean {
        if ((this.posX - posX in intArrayOf(-1,1)) && (this.posY - posY in intArrayOf(-3,3))) {
            return super.peutSeDeplacer(posX,posY)
        }
        if ((this.posX - posX in intArrayOf(-3,3)) && (this.posY - posY in intArrayOf(-1,1))) {
            return super.peutSeDeplacer(posX,posY)
        }
        return false

    }

    override fun pieceTrajectoire(posX: Int, posY: Int): Boolean {
        return false
    }
}
