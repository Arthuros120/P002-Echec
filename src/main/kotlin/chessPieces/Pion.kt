package chessPieces

import chessMain.Equipe
import kotlin.math.abs

class Pion(posY : Int, posX : Int, equipe : Equipe, symbole : String, name : String) : Piece(posY, posX, equipe, symbole, name) {

    override fun peutSeDeplacer(posY: Int, posX: Int): Boolean {

        val terrain = equipe.getTerrain()

        if (equipe.getColor()) {

            if (posY == positionY - 1 && (posX == positionX + 1 || posX == positionX - 1)) {

                if (terrain.getPosition(posY,posX) !is Vide) {

                    return super.peutSeDeplacer(posY,posX)
                }

            }

            if ((posX == positionX) && (posY < positionY) && (abs(positionY - posY) <= 2)) {

                if (!pieceTrajectoire(posY,posX)) {
                    return super.peutSeDeplacer(posY,posX)
                }

            }

        } else {

            if (posY == positionY + 1 && (posX == positionX + 1 || posX == positionX - 1)) {

                if (terrain.getPosition(posY,posX) !is Vide) {

                    return super.peutSeDeplacer(posY,posX)

                }

            }

            if ((posX == positionX) && (posY > positionY) && (abs(positionY - posY) <= 2)) {

                if (!pieceTrajectoire(posY,posX)) {
                    return super.peutSeDeplacer(posY,posX)
                }

            }

        }

        return false

    }

    override fun pieceTrajectoire(posY : Int ,posX : Int): Boolean {

        val terrain = equipe.getTerrain()

        if (equipe.getColor()) {

            for (caseY in posY until positionY) {

                if (terrain.getPosition(caseY, positionX) !is Vide) {

                    return true

                }

            }

        } else {

            for (caseY in posY downTo (positionY + 1)) {

                if (terrain.getPosition(caseY, positionX) !is Vide) {

                    return true

                }

            }

        }

        return false

    }
}