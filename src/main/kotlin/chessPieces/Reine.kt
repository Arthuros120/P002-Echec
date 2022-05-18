package chessPieces

import chessMain.Equipe
import kotlin.math.absoluteValue

class Reine(posY : Int, posX : Int, equipe : Equipe, symbole : String, name : String) : Piece(posY, posX, equipe, symbole, name)  {

    override fun peutSeDeplacer(posY : Int, posX : Int): Boolean {
        if (peutSeDeplacerROI(posY,posX) || peutSeDeplacerFOU(posY,posX) || peutSeDeplacerTOUR(posY,posX)) {
            return true
        }
        return false
    }

    override fun pieceTrajectoire(posY : Int, posX : Int): Boolean {return true}

    fun peutSeDeplacerROI(posY : Int, posX : Int): Boolean {
        if ((positionX - posX in arrayOf(-1,0,1)) && (positionY - posY in arrayOf(-1,0,1)) && (!pieceTrajectoireROI(posY,posX))) {
            return super.peutSeDeplacer(posY,posX)
        }
        return false
    }

    fun pieceTrajectoireROI(posY : Int, posX : Int): Boolean {
        if (terrain.getPosition(posY,posX) is Piece) {
            return true
        }
        return false
    }

    fun peutSeDeplacerTOUR(posY : Int, posX : Int): Boolean {

        if ((posX != positionX && posY == positionY) || (posX == positionX && posY != positionY))  {

            if (!pieceTrajectoireTOUR(posY,posX)) {
                return super.peutSeDeplacer(posY,posX)
            }

        }
        return false
    }

    fun pieceTrajectoireTOUR(posY : Int, posX : Int): Boolean {

        val terrain = equipe.getTerrain()

        if (posX == positionX){

            val caseX : Int = posX

            if (posY < positionY){

                for (caseY in posY until positionY){

                    if (terrain.getPosition(caseY, caseX) !is Vide && posY != caseY){

                        return true

                    }

                }

            } else {

                for (caseY in posY downTo  (positionY + 1)){

                    if (terrain.getPosition(caseY, caseX) !is Vide && posY != caseY){

                        return true

                    }

                }

            }

        }else{

            val caseY : Int = posY

            if (posX < positionX){

                for (caseX in posX until positionX){

                    if (terrain.getPosition(caseY, caseX) !is Vide && posX != caseX){

                        return true

                    }

                }

            } else {

                for (caseX in posX downTo  (positionX + 1)){

                    if (terrain.getPosition(caseY, caseX) !is Vide && posX == caseX){

                        return true

                    }

                }

            }

        }

        return false

    }

    fun peutSeDeplacerFOU(posY : Int, posX : Int): Boolean {
        if (((positionX - posX).absoluteValue == (positionY - posY).absoluteValue) && (!pieceTrajectoireFOU(posY,posX))) {
            return super.peutSeDeplacer(posY,posX)
        }
        return false
    }

    fun pieceTrajectoireFOU(posY : Int, posX : Int): Boolean {
        var cpt = positionY
        if (positionX > posX) {
            for (i in posX+1 downTo  (positionX + 1)) {

                if (cpt < posY) {
                    cpt += 1
                }
                else {
                    cpt -=1
                }

                if (terrain.getPosition(cpt,i) !is Vide  && cpt != posY && i != posX) {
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
