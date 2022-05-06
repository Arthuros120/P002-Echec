package chessPieces

import chessMain.Equipe

class Pion(posX : Int, posY : Int, equipe : Equipe, symbole : String, name : String) : Piece(posX, posY, equipe, symbole, name) {

    override fun peutSeDeplacer(posX: Int, posY: Int): Boolean {

        if(equipe.getColor()){

            if ((posX != positionX) || (posY < positionY) || (positionY > 2)){

                return false

            }

        }else{

            //TODO

        }

        return false

    }

    override fun pieceTrajectoire(posX: Int, posY: Int): Boolean {
        TODO("Not yet implemented")
    }
}