package chessPieces

import chessMain.Equipe
import kotlin.math.absoluteValue

class Reine(posX : Int, posY : Int, equipe : Equipe, symbole : String, name : String) : Piece(posX, posY, equipe, symbole, name)  {

    override fun peutSeDeplacer(posX: Int, posY: Int): Boolean {
        if (peutSeDeplacerROI(posX, posY) || peutSeDeplacerFOU(posX, posY) || peutSeDeplacerTOUR(posX, posY)) {
            return true
        }
        return false
    }

    override fun pieceTrajectoire(posX: Int, posY: Int): Boolean {return true}

    fun peutSeDeplacerROI(posX: Int, posY: Int): Boolean {
        if ((positionX - posX in arrayOf(-1,0,1)) && (positionY - posY in arrayOf(-1,0,1)) && (!pieceTrajectoireROI(posX,posY))) {
            return super.peutSeDeplacer(posX, posY)
        }
        return false
    }

    fun pieceTrajectoireROI(posX: Int, posY: Int): Boolean {
        if (terrain.getPosition(posX,posY) is Piece) {
            return true
        }
        return false
    }

    fun peutSeDeplacerTOUR(posX: Int, posY: Int): Boolean {

        if ((posX != positionX && posY == positionY) || (posX == positionX && posY != positionY))  {

            if (!pieceTrajectoireTOUR(posX, posY)) {
                return super.peutSeDeplacer(posX, posY)
            }

        }
        return false
    }

    fun pieceTrajectoireTOUR(posX: Int, posY: Int): Boolean {

        val terrain = equipe.getTerrain()

        if (posX == positionX){

            val caseX : Int = posX

            if (posY < positionY){

                for (caseY in posY until positionY){

                    if (terrain.getPosition(caseX, caseY) !is Vide){

                        return true

                    }

                }

            } else {

                for (caseY in posY downTo  positionY){

                    if (terrain.getPosition(caseX, caseY) !is Vide){

                        return true

                    }

                }

            }

        }else{

            val caseY : Int = posY

            if (posX < positionX){

                for (caseX in posX until positionX){

                    if (terrain.getPosition(caseX, caseY) !is Vide){

                        return true

                    }

                }

            } else {

                for (caseX in posX downTo  positionX){

                    if (terrain.getPosition(caseX, caseY) !is Vide){

                        return true

                    }

                }

            }

        }

        return false

    }

    fun peutSeDeplacerFOU(posX: Int, posY: Int): Boolean {
        if (((positionX - posX).absoluteValue == (positionY - posY).absoluteValue) && (!pieceTrajectoireFOU(posX,posY))) {
            return super.peutSeDeplacer(posX,posY)
        }
        return false
    }

    fun pieceTrajectoireFOU(posX: Int, posY: Int): Boolean {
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
