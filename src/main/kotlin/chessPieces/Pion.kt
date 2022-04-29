package chessPieces

import chessMain.Equipe

class Pion(posX : Int, posY : Int, equipe : Equipe, symbole : String, name : String) : Piece(posX, posY, equipe, symbole, name) {

    override fun seDeplacer(posX: Int, posY: Int) {

    }

    override fun peutSeDeplacer(posX: Int, posY: Int): Boolean {
        TODO("Not yet implemented")
    }

    override fun pieceTrajectoire(posX: Int, posY: Int): Boolean {
        TODO("Not yet implemented")
    }
}