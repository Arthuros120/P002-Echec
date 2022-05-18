package chessPieces

import chessMain.Equipe

class Cavalier(posY : Int, posX : Int,  equipe : Equipe, symbole : String, name : String) : Piece(posY, posX, equipe, symbole, name) {

    override fun peutSeDeplacer(posY : Int, posX : Int): Boolean {

        if (((positionX - posX) in intArrayOf(-1,1)) && ((positionY - posY) in intArrayOf(-2,2))) {
            return super.peutSeDeplacer(posY,posX)
        }

        if (((positionX - posX) in intArrayOf(-2,2)) && ((positionY - posY) in intArrayOf(-1,1))) {
            return super.peutSeDeplacer(posY,posX)
        }
        return false

    }

    override fun pieceTrajectoire(posY : Int, posX : Int): Boolean {
        return false
    }
}
