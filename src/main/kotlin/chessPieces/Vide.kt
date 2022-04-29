package chessPieces

import chessMain.Equipe

class Vide(equipe: Equipe) : Piece(-2, -2, equipe, " ", "Vide"){

    override fun seDeplacer(posX: Int, posY: Int) {}

    override fun peutSeDeplacer(posX: Int, posY: Int): Boolean {
        return false
    }

    override fun pieceTrajectoire(posX: Int, posY: Int): Boolean {return false}
}
