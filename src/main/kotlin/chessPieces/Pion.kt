package chessPieces

import chessMain.Equipe
import kotlin.math.abs

class Pion(posX : Int, posY : Int, equipe : Equipe, symbole : String, name : String) : Piece(posX, posY, equipe, symbole, name) {

    override fun peutSeDeplacer(posX: Int, posY: Int): Boolean {

        val terrain = equipe.getTerrain()

        if (equipe.getColor()) {

            println("im here")

            if ((posX != positionX) && (posY < positionY) && (abs(positionY - posY) <= 2)) {

                println("why not")

                if (!pieceTrajectoire(posX, posY)) {
                    return super.peutSeDeplacer(posX, posY)
                }

            }

            if (posY == positionY + 1 && (posX == positionX + 1 || posX == positionX - 1)) {

                if (terrain.getPosition(posX, posY) !is Vide) {

                    return super.peutSeDeplacer(posX, posY)c)
                }

            }

        } else {

            if ((posX != positionX) && (posY > positionY) && (abs(positionY - posY) <= 2)) {

                if (!pieceTrajectoire(posX, posY)) {
                    return super.peutSeDeplacer(posX, posY)
                }

            }

            if (posY == positionY - 1 && (posX == positionX + 1 || posX == positionX - 1)) {

                if (terrain.getPosition(posX, posY) !is Vide) {

                    return super.peutSeDeplacer(posX, posY)

                }

            }

        }

        return false

    }

    override fun pieceTrajectoire(posX: Int, posY: Int): Boolean {

        val terrain = equipe.getTerrain()

        if (equipe.getColor()) {

            for (caseY in posY until positionY) {

                if (terrain.getPosition(positionX, caseY) !is Vide) {

                    return true

                }

            }

        } else {

            for (caseY in posY downTo  positionY) {

                if (terrain.getPosition(positionX, caseY) !is Vide) {

                    return true

                }

            }

        }

        return false

    }
}