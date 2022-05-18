package chessPieces

import chessMain.Equipe

class Roi(posY : Int, posX : Int, equipe : Equipe, symbole : String, name : String) : Piece(posY, posX, equipe, symbole, name)  {

    override fun peutSeDeplacer(posY : Int, posX : Int): Boolean {
        if (((positionX - posX) in arrayOf(-1,0,1)) && ((positionY - posY) in arrayOf(-1,0,1)) && (!pieceTrajectoire(posY,posX))) {
            return super.peutSeDeplacer(posY,posX)
        }
        return false
    }

    override fun pieceTrajectoire(posY : Int, posX : Int): Boolean {
        return false
    }

}
