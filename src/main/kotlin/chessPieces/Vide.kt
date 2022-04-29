package chessPieces

import chessMain.Equipe

class Vide(equipe: Equipe) : Piece(-2, -2, equipe, " ", "Vide"){

    override fun seDeplacer(posX: Int, posY: Int) {
        TODO("Null")
    }

    override fun peuSeDeplacer(posX: Int, posY: Int): Boolean {
        return false
    }

    override fun attaquer(poxX: Int, posY: Int) {
        TODO("Null")
    }

    override fun peutAttaquer(poxX: Int, posY: Int): Boolean {
        return false
    }
}
