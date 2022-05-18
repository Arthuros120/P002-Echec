package chessPieces

import chessMain.Equipe
import kotlin.math.absoluteValue

class Fou(posY : Int, posX : Int, equipe : Equipe, symbole : String, name : String) : Piece(posY, posX, equipe, symbole, name) {

    override fun peutSeDeplacer(posY : Int, posX : Int): Boolean {
        if (((positionX - posX).absoluteValue == (positionY - posY).absoluteValue) && (!pieceTrajectoire(posY,posX))) {
            return super.peutSeDeplacer(posY,posX)
        }
        return false
    }

    override fun pieceTrajectoire(posY : Int, posX : Int) : Boolean {
        var cpt = positionY
        if (positionX > posX) {
            for (i in posX+1 downTo  (positionX + 1)) {

                if (cpt < posY) {
                    cpt += 1
                }
                else {
                    cpt -=1
                }

                if (terrain.getPosition(cpt,i) !is Vide && cpt != posY && i != posX) {
                    return true
                }
            }
        }
        else {
            for (i in posX+1 until positionX) {
                if (cpt < posY) {
                    cpt += 1
                }
                else {
                    cpt -=1
                }
                if (terrain.getPosition(cpt,i) !is Vide && cpt != posY) {
                    return true
                }
            }
        }
        return false
    }

}
