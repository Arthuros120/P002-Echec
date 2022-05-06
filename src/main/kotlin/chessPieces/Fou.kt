package chessPieces

import chessMain.Equipe
import kotlin.math.absoluteValue

class Fou(posX : Int, posY : Int, equipe : Equipe, symbole : String, name : String) : Piece(posX, posY, equipe, symbole, name) {

    override fun peutSeDeplacer(posX: Int, posY: Int): Boolean {
        if (((positionX - posX).absoluteValue == (positionY - posY).absoluteValue) && (!pieceTrajectoire(posX,posY))) {
            return super.peutSeDeplacer(posX,posY)
        }
        return false
    }

    override fun pieceTrajectoire(posX: Int, posY: Int): Boolean {
        var cpt = positionY
        if (positionX > posX) {
            for (i in posX+1 downTo 0) {
                if (cpt < posY) {
                    cpt += 1
                }
                else {
                    cpt -=1
                }
                if (terrain.getPosition(i,cpt) is Piece) {
                    return true
                }
            }
        }
        else {
            for (i in posX+1 until 8) {
                if (cpt < posY) {
                    cpt += 1
                }
                else {
                    cpt -=1
                }
                if (terrain.getPosition(i,cpt) is Piece) {
                    return true
                }
            }
        }
        return false
    }

}
