package chessPieces

import chessMain.Equipe

class Roi(posX : Int, posY : Int, equipe : Equipe, symbole : String, name : String) : Piece(posX, posY, equipe, symbole, name)  {

    override fun peutSeDeplacer(posX: Int, posY: Int): Boolean {
        if ((positionX - posX in arrayOf(-1,0,1)) && (positionY - posY in arrayOf(-1,0,1)) && (!pieceTrajectoire(posX,posY))) {
            return super.peutSeDeplacer(posX, posY)
        }
        return false
    }

    override fun pieceTrajectoire(posX: Int, posY: Int): Boolean {
        if (terrain.getPosition(posX,posY) is Piece) {
            return true
        }
        return false
    }

}
