package chessPieces

import chessMain.Equipe

class Tour(posX : Int, posY : Int, equipe : Equipe, symbole : String, name : String) : Piece(posX, posY, equipe, symbole, name)  {

    override fun seDeplacer(posX: Int, posY: Int) {
        TODO("Not yet implemented")
    }

    override fun peuSeDeplacer(posX: Int, posY: Int): Boolean {

        if ((posX != positionX && posY == positionY) || (posX == positionX && posY != positionY)) {

            if (!pieceTrajectoire(posX, posY)) {
                return super.peutSeDeplacer(posX, posY)
            }

        }
            return false
    }

    override fun pieceTrajectoire(posX: Int, posY: Int): Boolean {
        TODO("Not yet implemented")
    }
}
