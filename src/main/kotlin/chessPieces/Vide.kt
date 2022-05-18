package chessPieces

import chessMain.Equipe

class Vide(equipe: Equipe) : Piece(-2, -2, equipe, " ", "Vide"){

    override fun seDeplacer(posY : Int, posX : Int) {}

    override fun peutSeDeplacer(posY : Int, posX : Int): Boolean {
        return false
    }

    override fun pieceTrajectoire(posY : Int, posX : Int) : Boolean {return false}
}
