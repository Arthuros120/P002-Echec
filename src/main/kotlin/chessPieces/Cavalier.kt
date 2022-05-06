package chessPieces

import chessMain.Equipe

class Cavalier(posX : Int, posY : Int, equipe : Equipe, symbole : String, name : String) : Piece(posX, posY, equipe, symbole, name) {

    override fun peutSeDeplacer(posX : Int, posY : Int): Boolean {
        if ((positionX - posX in intArrayOf(-1,1)) && (positionY - posY in intArrayOf(-3,3))) {
            return super.peutSeDeplacer(posX,posY)
        }
        if ((positionX - posX in intArrayOf(-3,3)) && (positionY - posY in intArrayOf(-1,1))) {
            return super.peutSeDeplacer(posX,posY)
        }
        return false

    }

    override fun pieceTrajectoire(posX: Int, posY: Int): Boolean {
        return false
    }
}
