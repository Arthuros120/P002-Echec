package chessPieces

import chessMain.Equipe
import kotlin.math.absoluteValue

class Fou(posX : Int, posY : Int, equipe : Equipe, symbole : String, name : String) : Piece(posX, posY, equipe, symbole, name) {

    var posX : Int
    var posY : Int

    init {
        this.posX = posX
        this.posY = posY
    }

    override fun peuSeDeplacer(posX: Int, posY: Int): Boolean {
        if ((this.posX - posX).absoluteValue == (this.posY - posY).absoluteValue) {
            return super.peutSeDeplacer(posX,posY)
        }
    }

    override fun pieceTrajectoire(posX: Int, posY: Int): Boolean {

    }

}
